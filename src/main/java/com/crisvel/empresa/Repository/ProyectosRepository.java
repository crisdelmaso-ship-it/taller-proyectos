package com.crisvel.empresa.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.crisvel.empresa.Db.conexion;
import com.crisvel.empresa.Model.Proyectos;

@Repository
public class ProyectosRepository {

    public String CrearProyecto(Proyectos proyecto) {

        String resultado = "Proyecto no creado";

        String sql = "INSERT INTO proyectos (nombre_proyecto, descripcion_proyecto, fecha_inicio, fecha_final) VALUES (?, ?, ?, ?)";
        try (Connection conecction = conexion.getconnection();
                PreparedStatement preparedStatement = conecction.prepareStatement(sql)) {

            preparedStatement.setString(1, proyecto.getNombre_proyecto());
            preparedStatement.setString(2, proyecto.getDescripcion_proyecto());
            preparedStatement.setString(3, proyecto.getFecha_inicio());
            preparedStatement.setString(4, proyecto.getFecha_final());
            int rowsAffected = preparedStatement.executeUpdate();

            resultado = "proyecto creado exitosamente";

        } catch (Exception e) {
            resultado = "Error al crear el proyecto: " + e.getMessage();
        }
        return resultado;
    }

    public List<Proyectos> ListarPoyectos() {
        List<Proyectos> proyectosList = new ArrayList<>();
        String sql = "SELECT * FROM proyectos";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Proyectos proyecto = new Proyectos();
                proyecto.setId_proyecto(resultSet.getInt("id_proyecto"));
                proyecto.setNombre_proyecto(resultSet.getString("nombre_proyecto"));
                proyecto.setDescripcion_proyecto(resultSet.getString("descripcion_proyecto"));
                proyecto.setFecha_inicio(resultSet.getString("fecha_inicio"));
                proyecto.setFecha_final(resultSet.getString("fecha_final"));
                proyectosList.add(proyecto);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return proyectosList;
    }

    public void EliminarProyecto(int id_proyecto) {
        String sql = "DELETE FROM proyectos where id_proyecto = ?";
        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id_proyecto);
            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Proyecto eliminado correctamente");
            } else {
                System.out.println("No se encontró un proyecto con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public Proyectos buscarProyectoPorNombre(String nombre) {

        String sql = "SELECT * FROM proyectos WHERE nombre_proyecto LIKE ?";
        Proyectos proyecto = null;

        try (Connection conn = conexion.getconnection()) {

            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, "%" + nombre + "%");

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                proyecto = new Proyectos(
                        resultSet.getInt("id_proyecto"),
                        resultSet.getString("nombre_proyecto"),
                        resultSet.getString("descripcion_proyecto"),
                        resultSet.getString("fecha_inicio"),
                        resultSet.getString("fecha_final"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return proyecto;
    }

    public String ActualizarProyecto(Proyectos proyecto) {
        String resultado = "Proyecto no actualizado";
        String sql = "UPDATE proyectos SET nombre_proyecto = ?, descripcion_proyecto = ?, fecha_inicio = ?, fecha_final = ? WHERE id_proyecto = ?";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, proyecto.getNombre_proyecto());
            preparedStatement.setString(2, proyecto.getDescripcion_proyecto());
            preparedStatement.setString(3, proyecto.getFecha_inicio());
            preparedStatement.setString(4, proyecto.getFecha_final());
            preparedStatement.setInt(5, proyecto.getId_proyecto());

            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = "Proyecto actualizado exitosamente";
            } else {
                resultado = "No se encontró un proyecto con el ID especificado";
            }

        } catch (Exception e) {
            resultado = "Error al actualizar el proyecto: " + e.getMessage();
        }

        return resultado;
    }

    public Proyectos buscarProyectoPorId(int id_proyecto) {
        Proyectos proyecto = null;
        String sql = "SELECT * FROM proyectos WHERE id_proyecto = ?";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id_proyecto);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    proyecto = new Proyectos(
                            resultSet.getInt("id_proyecto"),
                            resultSet.getString("nombre_proyecto"),
                            resultSet.getString("descripcion_proyecto"),
                            resultSet.getString("fecha_inicio"),
                            resultSet.getString("fecha_final"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return proyecto;
    }

}
