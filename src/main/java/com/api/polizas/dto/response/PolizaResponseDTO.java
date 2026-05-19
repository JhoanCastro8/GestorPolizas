package com.api.polizas.dto.response;

import com.api.polizas.enums.EstadoPoliza;
import com.api.polizas.enums.TipoPoliza;

import java.math.BigDecimal;

public record PolizaResponseDTO(
        Long id,
        String numeroPoliza,
        TipoPoliza tipo,
        EstadoPoliza estado,
        BigDecimal canonMensual,
        BigDecimal valorPrima) {
}
