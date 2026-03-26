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

import com.crisvel.empresa.Dto.EmpleadoRequestDto;
import com.crisvel.empresa.Model.Empleado;
import com.crisvel.empresa.Model.Proyectos;
import com.crisvel.empresa.Repository.EmpleadoRepository;
import com.crisvel.empresa.service.EmpleadoService;

@RestController
@RequestMapping("/empleado")
public class EmpleadoController {

    @Autowired
    EmpleadoService empleadoService;

    @PostMapping
    public String CrearEmpleado(@RequestBody EmpleadoRequestDto empleado) {
        return empleadoService.CrearEmpleado(empleado);
    }

    @GetMapping
    public List<Empleado> listarEmpleados() {
        return empleadoService.listarEmpleados(new EmpleadoRequestDto());
    }

    @DeleteMapping("/{id_empleado}")
    public void eliminarEmpleado(@PathVariable int id_empleado) {
        empleadoService.eliminarEmpleado(id_empleado);
    }

    @GetMapping("/buscar/{nombre}")
    public Empleado buscarEmpleadoPorNombre(@PathVariable String nombre) {
        return empleadoService.buscarEmpleadoPorNombre(nombre);
    }

    @GetMapping("/{id_empleado}")
    public Empleado buscarEmpleadoPorId(@PathVariable int id_empleado) {
        return empleadoService.buscarEmpleadoPorId(id_empleado);
    }

    @PutMapping("/{id_empleado}")
    public String actualizarEmpleado(@PathVariable int id_empleado, @RequestBody EmpleadoRequestDto dto) {
        return empleadoService.actualizarEmpleado(id_empleado, dto);
    }
}
