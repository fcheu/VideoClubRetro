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
import java.util.ArrayList;

/**
 *
 * @author torao
 */
public class Formato {
     private int id_formato;
    private String nombre_formato;

    public Formato(int id_formato, String nombre_formato) {
        this.id_formato = id_formato;
        this.nombre_formato = nombre_formato;
    }

    public int getId_formato() {
        return id_formato;
    }

    public void setId_formato(int id_formato) {
        this.id_formato = id_formato;
    }

    public String getNombre_formato() {
        return nombre_formato;
    }

    public void setNombre_formato(String nombre_formato) {
        this.nombre_formato = nombre_formato;
    }

    @Override
    public String toString() {
        return nombre_formato;
    }
    public static ArrayList<Formato> listarFormatos() {

    ArrayList<Formato> lista = new ArrayList<>();

    String sql = "SELECT * FROM formato";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return lista;
        }

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Formato f = new Formato(
                    rs.getInt("id_formato"),
                    rs.getString("nombre_formato")
            );

            lista.add(f);
        }

    } catch (SQLException e) {

        System.out.println(e.getMessage());
    }

    return lista;
}
}
