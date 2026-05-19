package com.api.polizas.service.impl;

import com.api.polizas.dto.request.RiesgoRequestDTO;
import com.api.polizas.dto.response.PolizaResponseDTO;
import com.api.polizas.dto.response.RiesgoResponseDTO;
import com.api.polizas.entity.PolizaEntity;
import com.api.polizas.entity.RiesgoEntity;
import com.api.polizas.enums.EstadoPoliza;
import com.api.polizas.enums.EstadoRiesgo;
import com.api.polizas.enums.TipoPoliza;
import com.api.polizas.exception.BusinessException;
import com.api.polizas.exception.NotFoundException;
import com.api.polizas.integration.CoreClient;
import com.api.polizas.repository.PolizaRepository;
import com.api.polizas.repository.RiesgoRepository;
import com.api.polizas.service.PolizaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class PolizaServiceImpl implements PolizaService {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;
    private final CoreClient coreClient;

    @Override
    @Transactional(readOnly = true)
    public List<PolizaResponseDTO> listar(
            TipoPoliza tipo,
            EstadoPoliza estado
    ) {

        log.info(
                "Consultando pólizas tipo {} estado {}",
                tipo,
                estado
        );

        return polizaRepository
                .findByTipoAndEstado(tipo, estado)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RiesgoResponseDTO> obtenerRiesgos(
            Long polizaId
    ) {

        log.info(
                "Consultando riesgos de póliza {}",
                polizaId
        );

        obtenerPoliza(polizaId);

        return riesgoRepository
                .findByPolizaId(polizaId)
                .stream()
                .map(riesgo ->
                        new RiesgoResponseDTO(
                                riesgo.getId(),
                                riesgo.getDescripcion(),
                                riesgo.getEstado()
                        )
                )
                .toList();
    }

    @Override
    public void renovar(Long id) {

        log.info(
                "Iniciando renovación póliza {}",
                id
        );

        PolizaEntity poliza = obtenerPoliza(id);

        if (poliza.getEstado()
                == EstadoPoliza.CANCELADA) {

            log.error(
                    "Intento renovación póliza cancelada {}",
                    id
            );

            throw new BusinessException(
                    "No se puede renovar una póliza cancelada"
            );
        }

        BigDecimal ipc = new BigDecimal("0.10");

        BigDecimal nuevoCanon =
                poliza.getCanonMensual()
                        .multiply(
                                BigDecimal.ONE.add(ipc)
                        );

        poliza.setCanonMensual(nuevoCanon);

        poliza.setValorPrima(
                nuevoCanon.multiply(
                        BigDecimal.valueOf(12)
                )
        );

        poliza.setEstado(
                EstadoPoliza.RENOVADA
        );

        polizaRepository.save(poliza);

        log.info(
                "Póliza {} renovada exitosamente",
                id
        );

        coreClient.enviarEvento(
                "RENOVACION",
                poliza.getId()
        );
    }

    @Override
    public void cancelar(Long id) {

        PolizaEntity poliza = obtenerPoliza(id);

        poliza.setEstado(
                EstadoPoliza.CANCELADA
        );

        poliza.getRiesgos()
                .forEach(riesgo ->
                        riesgo.setEstado(
                                EstadoRiesgo.CANCELADO
                        )
                );

        polizaRepository.save(poliza);

        log.info(
                "Póliza {} cancelada correctamente",
                id
        );

        coreClient.enviarEvento(
                "CANCELACION",
                poliza.getId()
        );
    }

    @Override
    public void agregarRiesgo(
            Long polizaId,
            RiesgoRequestDTO dto
    ) {

        PolizaEntity poliza = obtenerPoliza(polizaId);

        if (poliza.getTipo()
                == TipoPoliza.INDIVIDUAL
                &&
                !poliza.getRiesgos().isEmpty()) {

            throw new BusinessException(
                    "Una póliza individual solo puede tener un riesgo"
            );
        }

        RiesgoEntity riesgo = RiesgoEntity.builder()
                .descripcion(dto.descripcion())
                .estado(EstadoRiesgo.ACTIVO)
                .poliza(poliza)
                .build();

        riesgoRepository.save(riesgo);

        coreClient.enviarEvento(
                "RIESGO_AGREGADO",
                poliza.getId()
        );
    }

    private PolizaEntity obtenerPoliza(Long id) {

        return polizaRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Póliza no encontrada"
                        )
                );
    }

    private PolizaResponseDTO toResponse(
            PolizaEntity poliza
    ) {

        return new PolizaResponseDTO(
                poliza.getId(),
                poliza.getNumeroPoliza(),
                poliza.getTipo(),
                poliza.getEstado(),
                poliza.getCanonMensual(),
                poliza.getValorPrima()
        );
    }
}
