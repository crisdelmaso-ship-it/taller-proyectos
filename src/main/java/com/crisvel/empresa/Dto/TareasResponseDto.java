package com.crisvel.empresa.Dto;

public class TareasResponseDto {
    private int id_tarea;
    private String nombre;
    private String descripcion;
    private String fecha_inicio;
    private String fecha_final;
    private String estado;
    private int id_empleado;
    private int id_proyecto;

    public TareasResponseDto() {
    }

    public TareasResponseDto(int id_tarea, String nombre, String descripcion, String fecha_inicio,
            String fecha_final, String estado, int id_empleado, int id_proyecto) {
        this.id_tarea = id_tarea;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha_inicio = fecha_inicio;
        this.fecha_final = fecha_final;
        this.estado = estado;
        this.id_empleado = id_empleado;
        this.id_proyecto = id_proyecto;

    }
}