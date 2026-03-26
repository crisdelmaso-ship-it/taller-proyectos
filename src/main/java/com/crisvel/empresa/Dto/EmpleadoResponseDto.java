package com.crisvel.empresa.Dto;

public class EmpleadoResponseDto {

    private int id_empleado;
    private String nombre;
    private String cargo;
    private String email;

    public EmpleadoResponseDto() {
    }

    public EmpleadoResponseDto(int id_empleado, String nombre, String cargo, String email) {
        this.id_empleado = id_empleado;
        this.nombre = nombre;
        this.cargo = cargo;
        this.email = email;
    }
}
