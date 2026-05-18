package com.gestionpolizas.apipolizas.services;

import com.gestionpolizas.apipolizas.dtos.AgregarRiesgoDTO;
import com.gestionpolizas.apipolizas.exceptions.BusinessException;
import com.gestionpolizas.apipolizas.exceptions.NotFoundException;
import com.gestionpolizas.apipolizas.models.*;
import com.gestionpolizas.apipolizas.repositories.IPolizaRepository;
import com.gestionpolizas.apipolizas.repositories.IRiesgoRepository;
import com.gestionpolizas.apipolizas.services.Interfaces.IPolizaService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;



import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor

public class PolizaService implements IPolizaService {
    private final IPolizaRepository polizaRepository;
    private final IRiesgoRepository riesgoRepository;

    @Override
    public List<Poliza> listarPolizas(TipoPoliza tipo, EstadoPoliza estado) {
        return polizaRepository.findByTipoAndEstado(tipo, estado);
    }

    @Override
    public List<Riesgo> listarRiesgos(Long polizaId) {
        return riesgoRepository.findByPoliza_Id(polizaId);
    }

    @Override
    public Poliza renovarPoliza(Long polizaId, Double ipc) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new NotFoundException("Póliza no encontrada"));

        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new BusinessException("No sepuede renovar poliza por estar en estado cancelada");
        }

        Double nuevoCanon = poliza.getValorCanon() * (1 + ipc / 100);
        Double nuevaPrima = poliza.getValorPrima() * (1 + ipc / 100);

        poliza.setValorCanon(nuevoCanon);
        poliza.setValorPrima(nuevaPrima);
        poliza.setEstado(EstadoPoliza.RENOVADA);

        log.info("Renovando póliza {} con IPC {}", polizaId, ipc);

        return polizaRepository.save(poliza);
    }

    @Override
    public Poliza cancelarPoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        poliza.setEstado(EstadoPoliza.CANCELADA);

        poliza.getRiesgos().forEach(riesgo -> {
            riesgo.setEstado(EstadoRiesgo.CANCELADO);
            riesgoRepository.save(riesgo);
        });

        log.info("Cancelando póliza {} y todos sus riesgos", polizaId);

        return polizaRepository.save(poliza);
    }

    @Override
    public Riesgo agregarRiesgo(Long polizaId, AgregarRiesgoDTO dto) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Póliza no encontrada"));

        if (poliza.getTipo() != TipoPoliza.COLECTIVA) {
            throw new RuntimeException("Solo se pueden agregar riesgos a pólizas colectivas");
        }

        Riesgo riesgo = new Riesgo();
        riesgo.setDescripcion(dto.getDescripcion());
        riesgo.setPoliza(poliza);
        riesgo.setEstado(EstadoRiesgo.ACTIVO);

        log.info("Agregando riesgo a póliza {}", polizaId);

        return riesgoRepository.save(riesgo);
    }
}
