package com.crisvel.empresa.Dto;

import ch.qos.logback.core.model.conditional.ElseModel;

public class EmpleadoRequestDto {

    private String nombre;
    private String cargo;
    private String email;

    public EmpleadoRequestDto() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
