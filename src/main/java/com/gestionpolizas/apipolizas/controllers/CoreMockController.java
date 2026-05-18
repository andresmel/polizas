package com.gestionpolizas.apipolizas.controllers;

import com.gestionpolizas.apipolizas.dtos.EventoDTO;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/core-mock")
class CoreMockController {
    @PostMapping("/evento")
    public ResponseEntity<String> recibirEvento(@RequestBody EventoDTO evento) {
        log.info("Evento enviado al CORE: evento={}, polizaId={}",
                evento.getEvento(), evento.getPolizaId());
        return ResponseEntity.ok("Evento recibido por el CORE");
    }
}
