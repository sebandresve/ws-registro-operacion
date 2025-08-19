package com.ejemplo.ws_registro_operacion.dto;

public class ConsultaResponse {
    private long numeroRegistro;
    private int operacion;

    public ConsultaResponse(long numeroRegistro, int operacion) {
        this.numeroRegistro = numeroRegistro;
        this.operacion = operacion;
    }

    public long getNumeroRegistro() {
        return numeroRegistro;
    }

    public int getOperacion() {
        return operacion;
    }

}