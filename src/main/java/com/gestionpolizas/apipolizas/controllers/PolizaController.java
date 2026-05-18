package com.gestionpolizas.apipolizas.controllers;

import com.gestionpolizas.apipolizas.dtos.AgregarRiesgoDTO;
import com.gestionpolizas.apipolizas.dtos.PolizaResponseDTO;
import com.gestionpolizas.apipolizas.dtos.RenovarPolizaDTO;
import com.gestionpolizas.apipolizas.dtos.RiesgoResponseDTO;
import com.gestionpolizas.apipolizas.mappers.PolizaMapper;
import com.gestionpolizas.apipolizas.models.EstadoPoliza;
import com.gestionpolizas.apipolizas.models.TipoPoliza;
import com.gestionpolizas.apipolizas.services.Interfaces.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/polizas")
@RequiredArgsConstructor
public class PolizaController {

    private final IPolizaService polizaService;

    @GetMapping
    public ResponseEntity<List<PolizaResponseDTO>> listarPolizas(
            @RequestParam TipoPoliza tipo,
            @RequestParam EstadoPoliza estado) {
        List<PolizaResponseDTO> result = polizaService.listarPolizas(tipo, estado)
                .stream()
                .map(PolizaMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}/riesgos")
    public ResponseEntity<List<RiesgoResponseDTO>> listarRiesgos(@PathVariable Long id) {
        List<RiesgoResponseDTO> result = polizaService.listarRiesgos(id)
                .stream()
                .map(PolizaMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/{id}/renovar")
    public ResponseEntity<PolizaResponseDTO> renovarPoliza(
            @PathVariable Long id,
            @RequestBody RenovarPolizaDTO dto) {
        return ResponseEntity.ok(PolizaMapper.toDTO(polizaService.renovarPoliza(id, dto.getIpc())));
    }

    @PostMapping("/{id}/cancelar")
    public ResponseEntity<PolizaResponseDTO> cancelarPoliza(@PathVariable Long id) {
        return ResponseEntity.ok(PolizaMapper.toDTO(polizaService.cancelarPoliza(id)));
    }

    @PostMapping("/{id}/riesgos")
    public ResponseEntity<RiesgoResponseDTO> agregarRiesgo(
            @PathVariable Long id,
            @RequestBody AgregarRiesgoDTO dto) {
        return ResponseEntity.ok(PolizaMapper.toDTO(polizaService.agregarRiesgo(id, dto)));
    }
}