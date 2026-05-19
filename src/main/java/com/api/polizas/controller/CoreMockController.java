package com.api.polizas.controller;

import com.api.polizas.dto.CoreEventoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    @PostMapping("/evento")
    public ResponseEntity<Void> evento(
            @RequestBody CoreEventoDTO dto
    ) {

        log.info(
                "Evento recibido CORE MOCK: {}",
                dto
        );

        return ResponseEntity.ok().build();
    }
}
