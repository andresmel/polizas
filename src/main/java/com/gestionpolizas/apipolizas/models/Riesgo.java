package com.gestionpolizas.apipolizas.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "riesgos")
public class Riesgo extends BaseDomainEntity{

    @Column(nullable = false)
    private String descripcion;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoRiesgo estado;

    @ManyToOne
    @JoinColumn(name = "poliza_id", nullable = false)
    private Poliza poliza;
}
