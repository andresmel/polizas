package com.gestionpolizas.apipolizas.controllers;

import com.gestionpolizas.apipolizas.services.Interfaces.IRiesgoService;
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
    private final IRiesgoService riesgoService;

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelarRiesgo(@PathVariable Long id) {
        riesgoService.cancelarRiesgo(id);
        return ResponseEntity.noContent().build();
    }


}
