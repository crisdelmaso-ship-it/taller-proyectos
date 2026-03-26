package com.crisvel.empresa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.crisvel.empresa.Dto.ProyectoRequestDto;
import com.crisvel.empresa.Dto.ProyectoResponseDto;
import com.crisvel.empresa.Model.Proyectos;
import com.crisvel.empresa.Repository.ProyectosRepository;

@Service
public class ProyectoService {

    @Autowired
    ProyectosRepository proyectosRepository;

    public String CrearProyecto(ProyectoRequestDto dto) {
        Proyectos proyecto = new Proyectos();
        proyecto.setNombre_proyecto(dto.getNombre_proyecto());
        proyecto.setDescripcion_proyecto(dto.getDescripcion_proyecto());
        proyecto.setFecha_inicio(dto.getFecha_inicio());
        proyecto.setFecha_final(dto.getFecha_final());
        return proyectosRepository.CrearProyecto(proyecto);
    }

    public List<Proyectos> listarProyectos(ProyectoResponseDto responseDto) {
        return proyectosRepository.ListarPoyectos();
    }

    public void eliminarProyecto(int id_proyecto) {
        proyectosRepository.EliminarProyecto(id_proyecto);
    }

    public Proyectos buscarProyectoPorNombre(String nombre_proyecto) {
        return proyectosRepository.buscarProyectoPorNombre(nombre_proyecto);
    }

    public String actualizarProyecto(int id_proyecto, ProyectoRequestDto dto) {
        Proyectos proyecto = new Proyectos();
        proyecto.setId_proyecto(id_proyecto);
        proyecto.setNombre_proyecto(dto.getNombre_proyecto());
        proyecto.setDescripcion_proyecto(dto.getDescripcion_proyecto());
        proyecto.setFecha_inicio(dto.getFecha_inicio());
        proyecto.setFecha_final(dto.getFecha_final());
        return proyectosRepository.ActualizarProyecto(proyecto);
    }

    public Proyectos buscarProyectoPorId(int id_proyecto) {
        Proyectos proyecto = proyectosRepository.buscarProyectoPorId(id_proyecto);
        return proyecto;
    }

}
