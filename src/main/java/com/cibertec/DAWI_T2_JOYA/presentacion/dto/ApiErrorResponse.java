package com.cibertec.DAWI_T2_JOYA.presentacion.dto;

public class ApiErrorResponse {
    private String mensaje;
    private int codigo;

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}
