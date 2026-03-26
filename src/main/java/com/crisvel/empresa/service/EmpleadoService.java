package com.crisvel.empresa.service;

import java.util.List;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crisvel.empresa.Dto.EmpleadoRequestDto;
import com.crisvel.empresa.Model.Empleado;
import com.crisvel.empresa.Repository.EmpleadoRepository;

@Service
public class EmpleadoService {

    @Autowired
    EmpleadoRepository empleadoRepository;

    public String CrearEmpleado(EmpleadoRequestDto dto) {
        Empleado empleado = new Empleado();
        empleado.setNombre(dto.getNombre());
        empleado.setCargo(dto.getCargo());
        empleado.setEmail(dto.getEmail());

        return empleadoRepository.crearEmpleado(empleado);
    }

    public List<Empleado> listarEmpleados(EmpleadoRequestDto dto) {
        return empleadoRepository.ListarEmpleados();
    }

    public void eliminarEmpleado(int id_empleado) {
        empleadoRepository.Eliminarempleado(id_empleado);
    }

    public Empleado buscarEmpleadoPorNombre(String nombre) {
        return empleadoRepository.buscarEmpleadoPorNombre(nombre);
    }

    public Empleado buscarEmpleadoPorId(int id_empleado) {
        return empleadoRepository.buscarPorID(id_empleado);
    }

    public String actualizarEmpleado(int id_empleado, EmpleadoRequestDto dto) {
        Empleado empleado = new Empleado();
        empleado.setId_empleado(id_empleado);
        empleado.setNombre(dto.getNombre());
        empleado.setCargo(dto.getCargo());
        empleado.setEmail(dto.getEmail());

        return empleadoRepository.ActualizarEmpleado(empleado);
    }

}
