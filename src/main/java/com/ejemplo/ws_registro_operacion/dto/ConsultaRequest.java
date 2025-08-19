package com.ejemplo.ws_registro_operacion.dto;

import jakarta.validation.constraints.NotNull;

public class ConsultaRequest {
    @NotNull
    private Long numeroRegistro;

    public Long getNumeroRegistro() {
        return numeroRegistro;
    }

    public void setNumeroRegistro(Long numeroRegistro) {
        this.numeroRegistro = numeroRegistro;
    }
}