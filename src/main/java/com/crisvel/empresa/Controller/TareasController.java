package com.crisvel.empresa.Controller;

import java.util.List;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crisvel.empresa.Dto.EmpleadoResponseDto;
import com.crisvel.empresa.Dto.TareaDetalleDTO;
import com.crisvel.empresa.Dto.TareasRequestDto;
import com.crisvel.empresa.Model.Proyectos;
import com.crisvel.empresa.Model.Tareas;
import com.crisvel.empresa.Repository.TareasRepository;
import com.crisvel.empresa.service.TareasService;

@RestController
@RequestMapping("/tareas")
public class TareasController {

    @Autowired
    TareasService tareasService;

    @PostMapping
    public String CrearTarea(@RequestBody TareasRequestDto tarea) {
        return tareasService.CrearTarea(tarea);
    }

    @GetMapping
    public List<Tareas> listarTareas() {
        return tareasService.listarTareas(new EmpleadoResponseDto());
    }

    @DeleteMapping("/{id_tarea}")
    public void eliminarTarea(@PathVariable int id_tarea) {
        tareasService.eliminarTarea(id_tarea);
    }

    @GetMapping("/nombre/{nombre}")
    public Tareas buscarTareaPorNombre(@PathVariable String nombre) {
        return tareasService.buscarTareaPorNombre(nombre);
    }

    @PutMapping("/{id_tarea}")
    public String actualizarTarea(@PathVariable int id_tarea, @RequestBody TareasRequestDto tarea) {
        return tareasService.actualizarTarea(id_tarea, tarea);
    }

    @GetMapping("/{id_tarea}")
    public Tareas buscarTareaPorId(@PathVariable int id_tarea) {
        return tareasService.buscarTareaPorId(id_tarea);
    }

}