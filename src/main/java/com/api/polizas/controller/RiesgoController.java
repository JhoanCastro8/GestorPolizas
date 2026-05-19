package com.api.polizas.controller;

import com.api.polizas.entity.RiesgoEntity;
import com.api.polizas.enums.EstadoRiesgo;
import com.api.polizas.exception.NotFoundException;
import com.api.polizas.repository.RiesgoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/riesgos")
@RequiredArgsConstructor
public class RiesgoController {

    private final RiesgoRepository riesgoRepository;

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(
            @PathVariable Long id
    ) {

        RiesgoEntity riesgo = riesgoRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Riesgo no encontrado"
                        )
                );

        riesgo.setEstado(
                EstadoRiesgo.CANCELADO
        );

        riesgoRepository.save(riesgo);

        return ResponseEntity.ok().build();
    }
}
