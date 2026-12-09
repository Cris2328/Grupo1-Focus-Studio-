package com.focusstudio.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class ServicioFotograficoForm {
    @NotBlank
    @Size(max = 120)
    private String nombre;

    @NotBlank
    @Size(max = 800)
    private String descripcion;

    @NotNull
    @DecimalMin("0.01")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal precio;

    @NotNull
    @Min(1)
    @Max(1439)
    private Integer duracionMinutos;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String x) {
        nombre = x;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String x) {
        descripcion = x;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal x) {
        precio = x;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer x) {
        duracionMinutos = x;
    }
}
