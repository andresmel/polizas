package com.gestionpolizas.apipolizas.repositories;


import com.gestionpolizas.apipolizas.models.EstadoPoliza;
import com.gestionpolizas.apipolizas.models.Poliza;
import com.gestionpolizas.apipolizas.models.TipoPoliza;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IPolizaRepository extends JpaRepository<Poliza,Long>{
    List<Poliza> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado);
}
