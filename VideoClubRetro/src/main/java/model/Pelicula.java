/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import Controller.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author torao
 */
public class Pelicula extends Obra{
    private int duracion;

    public Pelicula(int id_obra, String nombre, int anio,
                    String genero, int duracion) {

        super(id_obra, nombre, anio, genero);
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public String getTipoObra() {
        return "Pelicula";
    }  
    public static String insertPelicula(String nombre, int anio, String genero, int duracion) {

    String sqlObra = "INSERT INTO obra (nombre, anio, genero, tipo_obra) " + "VALUES (?, ?, ?, ?)";

    String sqlPelicula = "INSERT INTO pelicula (id_obra, duracion) " + "VALUES (?, ?)";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        con.setAutoCommit(false);

        try {

            PreparedStatement ps = con.prepareStatement(
                    sqlObra, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, nombre);
            ps.setInt(2, anio);
            ps.setString(3, genero);
            ps.setString(4, "Pelicula");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {

                int id = rs.getInt(1);

                PreparedStatement ps2 =
                        con.prepareStatement(sqlPelicula);

                ps2.setInt(1, id);
                ps2.setInt(2, duracion);

                ps2.executeUpdate();

                con.commit();

                return "Pelicula registrada correctamente.";
            }

            con.rollback();

        } catch (SQLException e) {

            con.rollback();
            return "Error: " + e.getMessage();
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "No se pudo registrar la pelicula.";
}
    public static String actualizarPelicula(int id, String nombre, int anio, String genero, int duracion) {

    String sqlObra = "UPDATE obra SET nombre = ?, anio = ?, " + "genero = ? WHERE id_obra = ? AND tipo_obra = 'Pelicula'";

    String sqlPelicula = "UPDATE pelicula SET duracion = ? " + "WHERE id_obra = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        con.setAutoCommit(false);

        try {

            PreparedStatement ps = con.prepareStatement(sqlObra);

            ps.setString(1, nombre);
            ps.setInt(2, anio);
            ps.setString(3, genero);
            ps.setInt(4, id);

            ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(sqlPelicula);

            ps2.setInt(1, duracion);
            ps2.setInt(2, id);

            int filas = ps2.executeUpdate();

            if (filas > 0) {

                con.commit();

                return "Pelicula actualizada correctamente.";
            }

            con.rollback();

        } catch (SQLException e) {

            con.rollback();
            return "Error: " + e.getMessage();
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "No se pudo actualizar la pelicula.";
}
    
}
