package com.gestionpolizas.apipolizas.services;


import com.gestionpolizas.apipolizas.exceptions.NotFoundException;
import com.gestionpolizas.apipolizas.models.EstadoRiesgo;
import com.gestionpolizas.apipolizas.models.Riesgo;
import com.gestionpolizas.apipolizas.repositories.IRiesgoRepository;

import com.gestionpolizas.apipolizas.services.Interfaces.IRiesgoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;



@Slf4j
@Service
@RequiredArgsConstructor
public class RiegoService implements IRiesgoService {

    private final IRiesgoRepository riesgoRepository;

    @Override
    public void cancelarRiesgo(Long riesgoId) {
        Riesgo riesgo = riesgoRepository.findById(riesgoId)
                .orElseThrow(() -> new NotFoundException("Riesgo no encontrado"));

        riesgo.setEstado(EstadoRiesgo.CANCELADO);
        riesgoRepository.save(riesgo);

        log.info("Riesgo {} cancelado", riesgoId);
    }
}
