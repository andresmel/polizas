package com.gestionpolizas.apipolizas.mappers;

import com.gestionpolizas.apipolizas.dtos.PolizaResponseDTO;
import com.gestionpolizas.apipolizas.dtos.RiesgoResponseDTO;
import com.gestionpolizas.apipolizas.models.Poliza;
import com.gestionpolizas.apipolizas.models.Riesgo;

public class PolizaMapper {

    public static PolizaResponseDTO toDTO(Poliza poliza) {
        PolizaResponseDTO dto = new PolizaResponseDTO();
        dto.setId(poliza.getId());
        dto.setTipo(poliza.getTipo());
        dto.setEstado(poliza.getEstado());
        dto.setFechaInicio(poliza.getFechaInicio());
        dto.setFechaFin(poliza.getFechaFin());
        dto.setValorCanon(poliza.getValorCanon());
        dto.setValorPrima(poliza.getValorPrima());
        dto.setTomador(poliza.getTomador());
        dto.setAsegurado(poliza.getAsegurado());
        dto.setBeneficiario(poliza.getBeneficiario());
        return dto;
    }

    public static RiesgoResponseDTO toDTO(Riesgo riesgo) {
        RiesgoResponseDTO dto = new RiesgoResponseDTO();
        dto.setId(riesgo.getId());
        dto.setDescripcion(riesgo.getDescripcion());
        dto.setEstado(riesgo.getEstado());
        return dto;
    }

}
