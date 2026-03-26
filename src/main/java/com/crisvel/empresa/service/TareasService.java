package com.crisvel.empresa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crisvel.empresa.Dto.EmpleadoResponseDto;
import com.crisvel.empresa.Dto.TareasRequestDto;
import com.crisvel.empresa.Model.Tareas;
import com.crisvel.empresa.Repository.TareasRepository;

@Service
public class TareasService {

    @Autowired
    TareasRepository tareasRepository;

    public String CrearTarea(TareasRequestDto dto) {
        Tareas tarea = new Tareas();
        tarea.setNombre(dto.getNombre());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFecha_inicio(dto.getFecha_inicio());
        tarea.setFecha_final(dto.getFecha_final());
        tarea.setEstado(dto.getEstado());
        tarea.setId_empleado(dto.getId_empleado());
        tarea.setId_proyecto(dto.getId_proyecto());
        return tareasRepository.CrearTarea(tarea);

    }

    public List<Tareas> listarTareas(EmpleadoResponseDto responseDto) {
        return tareasRepository.ListarTareas();
    }

    public void eliminarTarea(int id_tarea) {
        tareasRepository.EliminarTarea(id_tarea);
    }

    public Tareas buscarTareaPorNombre(String nombre) {
        return tareasRepository.buscarTareaPorNombre(nombre);
    }

    public String actualizarTarea(int id_tarea, TareasRequestDto dto) {
        Tareas tarea = new Tareas();
        tarea.setId_tarea(id_tarea);
        tarea.setNombre(dto.getNombre());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFecha_inicio(dto.getFecha_inicio());
        tarea.setFecha_final(dto.getFecha_final());
        tarea.setEstado(dto.getEstado());
        tarea.setId_empleado(dto.getId_empleado());
        tarea.setId_proyecto(dto.getId_proyecto());
        return tareasRepository.ActualizarTarea(tarea);
    }

    public Tareas buscarTareaPorId(int id_tarea) {
        return tareasRepository.TareaPorId(id_tarea);
    }

}
