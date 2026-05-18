package com.gestionpolizas.apipolizas.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name="polizas")
public class Poliza extends BaseDomainEntity{
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;

    @Column(nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false)
    private Double valorCanon;

    @Column(nullable = false)
    private Double valorPrima;

    private String tomador;
    private String asegurado;
    private String beneficiario;

    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL)
    private List<Riesgo> riesgos;


}
