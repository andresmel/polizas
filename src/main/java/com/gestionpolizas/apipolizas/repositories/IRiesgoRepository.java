package com.gestionpolizas.apipolizas.repositories;


import com.gestionpolizas.apipolizas.models.Riesgo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IRiesgoRepository extends JpaRepository<Riesgo, Long> {
    List<Riesgo> findByPoliza_Id(Long polizaId);
}
