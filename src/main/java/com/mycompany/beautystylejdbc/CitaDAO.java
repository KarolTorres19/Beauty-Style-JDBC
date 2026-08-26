package com.mycompany.beautystylejdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CitaDAO {

    // INSERTAR
    public boolean insertar(Cita cita) {
        String sql = "INSERT INTO citas (fecha, hora, estado, id_cliente, id_estilista, id_servicio) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cita.getFecha());
            sentencia.setString(2, cita.getHora());
            sentencia.setString(3, cita.getEstado());
            sentencia.setInt(4, cita.getIdCliente());
            sentencia.setInt(5, cita.getIdEstilista());
            sentencia.setInt(6, cita.getIdServicio());

            sentencia.executeUpdate();

            System.out.println("Cita insertada correctamente.");
            return true;

        } catch (SQLException e) {
            System.out.println("Error al insertar la cita: " + e.getMessage());
            return false;
        }
    }

    // CONSULTAR
    public void consultar() {
        String sql = "SELECT * FROM citas";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            System.out.println("Lista de citas:");

            while (resultado.next()) {
                System.out.println(
                    "ID: " + resultado.getInt("id_cita")
                    + " | Fecha: " + resultado.getString("fecha")
                    + " | Hora: " + resultado.getString("hora")
                    + " | Estado: " + resultado.getString("estado")
                    + " | Cliente: " + resultado.getInt("id_cliente")
                    + " | Estilista: " + resultado.getInt("id_estilista")
                    + " | Servicio: " + resultado.getInt("id_servicio")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar las citas: " + e.getMessage());
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Cita cita) {
        String sql = "UPDATE citas SET fecha = ?, hora = ?, estado = ?, "
                   + "id_cliente = ?, id_estilista = ?, id_servicio = ? "
                   + "WHERE id_cita = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, cita.getFecha());
            sentencia.setString(2, cita.getHora());
            sentencia.setString(3, cita.getEstado());
            sentencia.setInt(4, cita.getIdCliente());
            sentencia.setInt(5, cita.getIdEstilista());
            sentencia.setInt(6, cita.getIdServicio());
            sentencia.setInt(7, cita.getIdCita());

            sentencia.executeUpdate();

            System.out.println("Cita actualizada correctamente.");
            return true;

        } catch (SQLException e) {
            System.out.println("Error al actualizar la cita: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int idCita) {
        String sql = "DELETE FROM citas WHERE id_cita = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCita);

            sentencia.executeUpdate();

            System.out.println("Cita eliminada correctamente.");
            return true;

        } catch (SQLException e) {
            System.out.println("Error al eliminar la cita: " + e.getMessage());
            return false;
        }
    }
}
