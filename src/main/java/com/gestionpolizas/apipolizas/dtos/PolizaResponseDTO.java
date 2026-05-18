package com.gestionpolizas.apipolizas.dtos;
import com.gestionpolizas.apipolizas.models.EstadoPoliza;
import com.gestionpolizas.apipolizas.models.TipoPoliza;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PolizaResponseDTO {
    private Long id;
    private TipoPoliza tipo;
    private EstadoPoliza estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double valorCanon;
    private Double valorPrima;
    private String tomador;
    private String asegurado;
    private String beneficiario;
}
