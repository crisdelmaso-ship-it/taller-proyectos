package com.crisvel.empresa.Dto;

public class ProyectoResponseDto {

    private int id_proyecto;
    private String nombre_proyecto;
    private String descripcion_proyecto;
    private String fecha_inicio;
    private String fecha_final;

    public ProyectoResponseDto() {
    }

    public ProyectoResponseDto(int id_proyecto, String nombre_proyecto, String descripcion_proyecto,
            String fecha_inicio, String fecha_final) {
        this.id_proyecto = id_proyecto;
        this.nombre_proyecto = nombre_proyecto;
        this.descripcion_proyecto = descripcion_proyecto;
        this.fecha_inicio = fecha_inicio;
        this.fecha_final = fecha_final;
    }

}
