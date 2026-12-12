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
public class Serie extends Obra {
    private int temporadas;
    private int episodios;

    public Serie(int id_obra, String nombre, int anio,
                 String genero, int temporadas, int episodios) {

        super(id_obra, nombre, anio, genero);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public String getTipoObra() {
        return "Serie";
    } 
    public static String insertSerie(String nombre, int anio, String genero, int temporadas, int episodios) {

    String sqlObra = "INSERT INTO obra (nombre, anio, genero, tipo_obra) " + "VALUES (?, ?, ?, ?)";

    String sqlSerie = "INSERT INTO serie (id_obra, temporadas, episodios) " + "VALUES (?, ?, ?)";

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
            ps.setString(4, "Serie");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {

                int id = rs.getInt(1);

                PreparedStatement ps2 =
                        con.prepareStatement(sqlSerie);

                ps2.setInt(1, id);
                ps2.setInt(2, temporadas);
                ps2.setInt(3, episodios);

                ps2.executeUpdate();

                con.commit();

                return "Serie registrada correctamente.";
            }

            con.rollback();

        } catch (SQLException e) {

            con.rollback();
            return "Error: " + e.getMessage();
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "No se pudo registrar la serie.";
}
    public static String actualizarSerie(int id, String nombre, int anio, String genero, int temporadas, int episodios) {

    String sqlObra = "UPDATE obra SET nombre = ?, anio = ?, " + "genero = ? WHERE id_obra = ? AND tipo_obra = 'Serie'";

    String sqlSerie = "UPDATE serie SET temporadas = ?, " + "episodios = ? WHERE id_obra = ?";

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

            PreparedStatement ps2 = con.prepareStatement(sqlSerie);

            ps2.setInt(1, temporadas);
            ps2.setInt(2, episodios);
            ps2.setInt(3, id);

            int filas = ps2.executeUpdate();

            if (filas > 0) {

                con.commit();

                return "Serie actualizada correctamente.";
            }

            con.rollback();

        } catch (SQLException e) {

            con.rollback();
            return "Error: " + e.getMessage();
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "No se pudo actualizar la serie.";
}
    
}
