package com.api.polizas.dto.response;

import com.api.polizas.enums.EstadoRiesgo;

public record RiesgoResponseDTO(
        Long id,
        String descripcion,
        EstadoRiesgo estado) {
}
