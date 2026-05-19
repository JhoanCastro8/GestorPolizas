package com.api.polizas.service;

import com.api.polizas.dto.request.RiesgoRequestDTO;
import com.api.polizas.dto.response.PolizaResponseDTO;
import com.api.polizas.dto.response.RiesgoResponseDTO;
import com.api.polizas.enums.EstadoPoliza;
import com.api.polizas.enums.TipoPoliza;

import java.util.List;

public interface PolizaService {
    List<PolizaResponseDTO> listar(
            TipoPoliza tipo,
            EstadoPoliza estado
    );

    List<RiesgoResponseDTO> obtenerRiesgos(
            Long polizaId
    );

    void renovar(Long id);

    void cancelar(Long id);

    void agregarRiesgo(
            Long polizaId,
            RiesgoRequestDTO dto
    );
}
