package com.focusstudio.dto;

import jakarta.validation.constraints.*;

public class FotoPortafolioForm {
    @NotBlank
    @Size(max = 140)
    private String titulo;

    @NotBlank
    @Size(max = 1000)
    private String imagenUrl;

    @Size(max = 500)
    private String descripcion;

    private Long categoriaId;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String x) {
        titulo = x;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String x) {
        imagenUrl = x;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String x) {
        descripcion = x;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long x) {
        categoriaId = x;
    }
}
