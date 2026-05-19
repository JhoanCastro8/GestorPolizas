package com.api.polizas.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RiesgoRequestDTO(
        @NotBlank
        String descripcion) {
}
