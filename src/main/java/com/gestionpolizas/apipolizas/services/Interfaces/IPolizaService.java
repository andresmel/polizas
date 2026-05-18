package com.gestionpolizas.apipolizas.services.Interfaces;



import com.gestionpolizas.apipolizas.dtos.AgregarRiesgoDTO;
import com.gestionpolizas.apipolizas.models.EstadoPoliza;
import com.gestionpolizas.apipolizas.models.Poliza;
import com.gestionpolizas.apipolizas.models.Riesgo;
import com.gestionpolizas.apipolizas.models.TipoPoliza;

import java.util.List;

public interface IPolizaService {
    List<Poliza> listarPolizas(TipoPoliza tipo, EstadoPoliza estado);
    List<Riesgo> listarRiesgos(Long polizaId);
    Poliza renovarPoliza(Long polizaId, Double ipc);
    Poliza cancelarPoliza(Long polizaId);
    Riesgo agregarRiesgo(Long polizaId, AgregarRiesgoDTO dto);
}
