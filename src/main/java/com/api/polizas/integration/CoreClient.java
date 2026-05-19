package com.api.polizas.integration;

import com.api.polizas.dto.CoreEventoDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CoreClient {

    public void enviarEvento(
            String evento,
            Long polizaId
    ) {

        CoreEventoDTO dto =
                new CoreEventoDTO(
                        evento,
                        polizaId
                );

        log.info(
                "Evento enviado al CORE: {}",
                dto
        );
    }
}
