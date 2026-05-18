package com.gestionpolizas.apipolizas.dtos;

import com.gestionpolizas.apipolizas.models.EstadoRiesgo;
import lombok.Data;

@Data
public class RiesgoResponseDTO {
    private Long id;
    private String descripcion;
    private EstadoRiesgo estado;
}
