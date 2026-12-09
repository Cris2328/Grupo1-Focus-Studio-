package com.focusstudio.dto;

import jakarta.validation.constraints.*;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class DisponibilidadForm {
    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime inicio;

    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime fin;

    @Size(max = 250)
    private String observacion;

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime x) {
        inicio = x;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    public void setFin(LocalDateTime x) {
        fin = x;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String x) {
        observacion = x;
    }
}
