package com.gestionpolizas.apipolizas.config;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiException {
    private int status;
    private String mensaje;
    private LocalDateTime timestamp;

    public ApiException(int status, String mensaje) {
        this.status = status;
        this.mensaje = mensaje;
        this.timestamp = LocalDateTime.now();
    }
}
