package com.crisvel.empresa.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.crisvel.empresa.Db.conexion;
import com.crisvel.empresa.Dto.TareaDetalleDTO;
import com.crisvel.empresa.Model.Proyectos;
import com.crisvel.empresa.Model.Tareas;

@Repository
public class TareasRepository {

    public String CrearTarea(Tareas tarea) {

        String resultado = "Tarea no creada";

        String sql = "INSERT INTO tareas (nombre, descripcion, fecha_inicio, fecha_final, estado, id_empleado, id_proyecto) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conecction = conexion.getconnection();
                PreparedStatement preparedStatement = conecction.prepareStatement(sql)) {

            preparedStatement.setString(1, tarea.getNombre());
            preparedStatement.setString(2, tarea.getDescripcion());
            preparedStatement.setString(3, tarea.getFecha_inicio());
            preparedStatement.setString(4, tarea.getFecha_final());
            preparedStatement.setString(5, tarea.getEstado());
            preparedStatement.setInt(6, tarea.getId_empleado());
            preparedStatement.setInt(7, tarea.getId_proyecto());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                resultado = "tarea creada exitosamente";
            }

            resultado = "tarea creada exitosamente";

        } catch (Exception e) {
            resultado = "Error al crear la tarea: " + e.getMessage();
        }
        return resultado;
    }

    public List<Tareas> ListarTareas() {
        List<Tareas> tareasList = new ArrayList<>();
        String sql = "SELECT * FROM tareas";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Tareas tarea = new Tareas();
                tarea.setId_tarea(resultSet.getInt("id_tarea"));
                tarea.setNombre(resultSet.getString("nombre"));
                tarea.setDescripcion(resultSet.getString("descripcion"));
                tarea.setFecha_inicio(resultSet.getString("fecha_inicio"));
                tarea.setFecha_final(resultSet.getString("fecha_final"));
                tarea.setEstado(resultSet.getString("estado"));
                tarea.setId_empleado(resultSet.getInt("id_empleado"));
                tarea.setId_proyecto(resultSet.getInt("id_proyecto"));
                tareasList.add(tarea);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return tareasList;
    }

    public void EliminarTarea(int id_tarea) {
        String sql = "DELETE FROM tareas where id_tarea = ?";
        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id_tarea);
            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Tarea eliminada correctamente");
            } else {
                System.out.println("No se encontró una tarea con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public Tareas buscarTareaPorNombre(String nombre) {

        String sql = "SELECT * FROM tareas WHERE nombre LIKE ?";
        Tareas tarea = null;

        try (Connection conn = conexion.getconnection()) {

            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, "%" + nombre + "%");

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                tarea = new Tareas(
                        resultSet.getInt("id_tarea"),
                        resultSet.getString("nombre"),
                        resultSet.getString("descripcion"),
                        resultSet.getString("fecha_inicio"),
                        resultSet.getString("fecha_final"),
                        resultSet.getString("estado"),
                        resultSet.getInt("id_empleado"),
                        resultSet.getInt("id_proyecto"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tarea;
    }

    public String ActualizarTarea(Tareas tarea) {

        String resultado = "Tarea no actualizada";

        String sql = "UPDATE tareas SET nombre = ?, descripcion = ?, fecha_inicio = ?, fecha_final = ?, estado = ?, id_proyecto = ?, id_empleado = ? WHERE id_tarea = ?";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, tarea.getNombre());
            preparedStatement.setString(2, tarea.getDescripcion());
            preparedStatement.setString(3, tarea.getFecha_inicio());
            preparedStatement.setString(4, tarea.getFecha_final());
            preparedStatement.setString(5, tarea.getEstado());
            preparedStatement.setInt(6, tarea.getId_proyecto());
            preparedStatement.setInt(7, tarea.getId_empleado());
            preparedStatement.setInt(8, tarea.getId_tarea());

            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                resultado = "Tarea actualizada exitosamente";
            } else {
                resultado = "No se encontró una tarea con el ID especificado";
            }

        } catch (Exception e) {
            resultado = "Error al actualizar la tarea: " + e.getMessage();
        }

        return resultado;
    }

    public Tareas TareaPorId(int id_tarea) {
        Tareas tarea = null;
        String sql = "SELECT * FROM tareas WHERE id_tarea = ?";

        try (Connection connection = conexion.getconnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id_tarea);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    tarea = new Tareas(
                            resultSet.getInt("id_tarea"),
                            resultSet.getString("nombre"),
                            resultSet.getString("descripcion"),
                            resultSet.getString("fecha_inicio"),
                            resultSet.getString("fecha_final"),
                            resultSet.getString("estado"),
                            resultSet.getInt("id_proyecto"),
                            resultSet.getInt("id_empleado"));

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return tarea;
    }

    public List<TareaDetalleDTO> listarTareasConDetalles() {

        List<TareaDetalleDTO> lista = new ArrayList<>();

        String sql = "SELECT t.id_tarea, t.nombre, t.descripcion, t.fecha_inicio, t.fecha_final, t.estado, " +
                "p.nombre_proyecto, e.nombre AS nombre_empleado, e.cargo " +
                "FROM tareas t " +
                "INNER JOIN proyectos p ON t.id_proyecto = p.id_proyecto " +
                "INNER JOIN empleado e ON t.id_empleado = e.id_empleado";

        try (Connection connection = conexion.getconnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                TareaDetalleDTO tareaDetalleDTO = new TareaDetalleDTO();

                tareaDetalleDTO.setId_tarea(rs.getInt("id_tarea"));
                tareaDetalleDTO.setNombre(rs.getString("nombre"));
                tareaDetalleDTO.setDescripcion(rs.getString("descripcion"));
                tareaDetalleDTO.setFecha_inicio(rs.getString("fecha_inicio"));
                tareaDetalleDTO.setFecha_final(rs.getString("fecha_final"));
                tareaDetalleDTO.setEstado(rs.getString("estado"));
                tareaDetalleDTO.setNombre_proyecto(rs.getString("nombre_proyecto"));
                tareaDetalleDTO.setNombre_empleado(rs.getString("nombre_empleado"));
                tareaDetalleDTO.setCargo(rs.getString("cargo"));

                lista.add(tareaDetalleDTO);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

}
