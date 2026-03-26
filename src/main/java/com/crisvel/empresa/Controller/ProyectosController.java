package com.crisvel.empresa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crisvel.empresa.Dto.ProyectoRequestDto;
import com.crisvel.empresa.Dto.ProyectoResponseDto;
import com.crisvel.empresa.Model.Proyectos;
import com.crisvel.empresa.Repository.ProyectosRepository;
import com.crisvel.empresa.service.ProyectoService;

@RestController
@RequestMapping("/proyectos")
public class ProyectosController {

    @Autowired
    ProyectoService proyectoserService;

    @PostMapping
    public String CrearProyecto(@RequestBody ProyectoRequestDto proyecto) {
        return proyectoserService.CrearProyecto(proyecto);
    }

    @GetMapping
    public List<Proyectos> listarProyectos() {
        return proyectoserService.listarProyectos(new ProyectoResponseDto());
    }

    @DeleteMapping("/{id_proyecto}")
    public void eliminarProyecto(@PathVariable int id_proyecto) {
        proyectoserService.eliminarProyecto(id_proyecto);
    }

    @GetMapping("/buscar/{nombre_proyecto}")
    public Proyectos buscarProyectoPorNombre(@PathVariable String nombre_proyecto) {
        return proyectoserService.buscarProyectoPorNombre(nombre_proyecto);
    }

    @PutMapping("/{id_proyecto}")
    public String actualizarProyecto(@PathVariable int id_proyecto, @RequestBody ProyectoRequestDto dto) {
        return proyectoserService.actualizarProyecto(id_proyecto, dto);
    }

    @GetMapping("/id/{id_proyecto}")
    public Proyectos buscarProyectoPorId(@PathVariable int id_proyecto) {
        return proyectoserService.buscarProyectoPorId(id_proyecto);

    }
}
