package com.api.polizas.controller;

import com.api.polizas.dto.request.RiesgoRequestDTO;
import com.api.polizas.dto.response.PolizaResponseDTO;
import com.api.polizas.dto.response.RiesgoResponseDTO;
import com.api.polizas.enums.EstadoPoliza;
import com.api.polizas.enums.TipoPoliza;
import com.api.polizas.service.PolizaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/polizas")
@RequiredArgsConstructor
public class PolizaController {

    private final PolizaService polizaService;

    @GetMapping
    public ResponseEntity<List<PolizaResponseDTO>> listar(
            @RequestParam TipoPoliza tipo,
            @RequestParam EstadoPoliza estado
    ) {

        return ResponseEntity.ok(
                polizaService.listar(tipo, estado)
        );
    }

    @GetMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoResponseDTO>>
    obtenerRiesgos(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                polizaService.obtenerRiesgos(id)
        );
    }

    @PostMapping("/{id}/renovar")
    public ResponseEntity<Void> renovar(
            @PathVariable Long id
    ) {

        polizaService.renovar(id);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(
            @PathVariable Long id
    ) {

        polizaService.cancelar(id);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/riesgos")
    public ResponseEntity<Void> agregarRiesgo(
            @PathVariable Long id,
            @Valid @RequestBody RiesgoRequestDTO dto
    ) {

        polizaService.agregarRiesgo(id, dto);

        return ResponseEntity.ok().build();
    }
}
