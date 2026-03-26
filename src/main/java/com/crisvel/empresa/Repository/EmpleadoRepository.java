package com.crisvel.empresa.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.crisvel.empresa.Db.conexion;
import com.crisvel.empresa.Model.Empleado;
import com.crisvel.empresa.Model.Proyectos;

@Repository
public class EmpleadoRepository {

    public String crearEmpleado(Empleado empleado) {
        String resultado = "Empleado no creado";

        String sql = "INSERT INTO empleado (nombre, cargo, email) VALUES (?, ?, ?)";
        try (Connection conecction = conexion.getconnection();
                PreparedStatement preparedStatement = conecction.prepareStatement(sql)) {

            preparedStatement.setString(1, empleado.getNombre());
            preparedStatement.setString(2, empleado.getCargo());
            preparedStatement.setString(3, empleado.getEmail());
            int rowsAffected = preparedStatement.executeUpdate();

            resultado = "Empleado creado exitosamente";

        } catch (Exception e) {
            resultado = "Error al crear el empleado: " + e.getMessage();
        }
        return resultado;
    }

    public List<Empleado> ListarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleado";
        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Empleado empleado = new Empleado();
                empleado.setId_empleado(resultSet.getInt("id_empleado"));
                empleado.setNombre(resultSet.getString("nombre"));
                empleado.setCargo(resultSet.getString("cargo"));
                empleado.setEmail(resultSet.getString("email"));
                empleados.add(empleado);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return empleados;

    }

    public void Eliminarempleado(int id_empleado) {
        String sql = "DELETE FROM empleado where id_empleado = ?";
        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id_empleado);
            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Usuario eliminado correctamente");
            } else {
                System.out.println("No se encontró un usuario con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public Empleado buscarEmpleadoPorNombre(String nombre) {
        Empleado empleado = null;
        String sql = "SELECT * FROM empleado WHERE nombre LIKE ?";
        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, "%" + nombre + "%");
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    empleado = new Empleado();
                    empleado.setId_empleado(resultSet.getInt("id_empleado"));
                    empleado.setNombre(resultSet.getString("nombre"));
                    empleado.setCargo(resultSet.getString("cargo"));
                    empleado.setEmail(resultSet.getString("email"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
        return empleado;
    }

    public Empleado buscarPorID(int id_empleado) {
        Empleado empleado = null;
        String sql = "SELECT * FROM empleado WHERE id_empleado = ?";
        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id_empleado);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    empleado = new Empleado();
                    empleado.setId_empleado(resultSet.getInt("id_empleado"));
                    empleado.setNombre(resultSet.getString("nombre"));
                    empleado.setCargo(resultSet.getString("cargo"));
                    empleado.setEmail(resultSet.getString("email"));
                } else {
                    System.out.println("No se encontró un empleado con el ID especificado");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return empleado;
    }

    public String ActualizarEmpleado(Empleado empleado) {
        String resultado = "Empleado no actualizado";
        String sql = "UPDATE empleado SET nombre = ?, cargo = ?, email = ? WHERE id_empleado    = ?";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, empleado.getNombre());
            preparedStatement.setString(2, empleado.getCargo());
            preparedStatement.setString(3, empleado.getEmail());
            preparedStatement.setInt(4, empleado.getId_empleado());
            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = "Empleado actualizado exitosamente";
            } else {
                resultado = "No se encontró un empleado con el ID especificado";
            }

        } catch (Exception e) {
            resultado = "Error al actualizar el empleado: " + e.getMessage();
        }

        return resultado;
    }

}