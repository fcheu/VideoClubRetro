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
import java.util.ArrayList;

/**
 *
 * @author torao
 */
public abstract class Obra {
    private int id_obra;
    private String nombre;
    private int anio;
    private String genero;

    public Obra(int id_obra, String nombre, int anio, String genero) {
        this.id_obra = id_obra;
        this.nombre = nombre;
        this.anio = anio;
        this.genero = genero;
    }

    public int getId_obra() {
        return id_obra;
    }

    public void setId_obra(int id_obra) {
        this.id_obra = id_obra;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public abstract String getTipoObra();

    @Override
    public String toString() {
        return nombre;
    }
    
    public static void pruebaSelect() throws SQLException {

    String sql = "SELECT id_obra, nombre, anio, genero, tipo_obra FROM obra";

    try (Connection con = Conexion.conectar();
         Statement stmt = con.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {

            int id = rs.getInt("id_obra");
            String nombre = rs.getString("nombre");
            int anio = rs.getInt("anio");
            String genero = rs.getString("genero");
            String tipo = rs.getString("tipo_obra");

            System.out.println("ID: " + id + " | Nombre: " + nombre + " | Año: " + anio + " | Genero: " + genero + " | Tipo: " + tipo);
        }
    }
}
    public static String selectId(int idBuscado) {

    String sql = "SELECT * FROM obra WHERE id_obra = ?";

    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idBuscado);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            return "ID: " + rs.getInt("id_obra") +
                   " | Nombre: " + rs.getString("nombre") +
                   " | Año: " + rs.getInt("anio") +
                   " | Genero: " + rs.getString("genero") +
                   " | Tipo: " + rs.getString("tipo_obra");
        }

    } catch (SQLException e) {

        System.out.println(e.getMessage());
    }

    return "Obra no encontrada.";
}
    public static String borraPorId(int idBuscado) {

    String sqlEjemplar = "SELECT id_ejemplar FROM ejemplar WHERE id_obra = ?";
    String sqlPelicula = "DELETE FROM pelicula WHERE id_obra = ?";
    String sqlSerie = "DELETE FROM serie WHERE id_obra = ?";
    String sqlObra = "DELETE FROM obra WHERE id_obra = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        con.setAutoCommit(false);

        try {

            PreparedStatement ps = con.prepareStatement(sqlEjemplar);

            ps.setInt(1, idBuscado);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                con.rollback();
                return "La obra tiene ejemplares asociados.";
            }

            PreparedStatement ps2 = con.prepareStatement(sqlPelicula);

            ps2.setInt(1, idBuscado);
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement(sqlSerie);

            ps3.setInt(1, idBuscado);
            ps3.executeUpdate();

            PreparedStatement ps4 = con.prepareStatement(sqlObra);

            ps4.setInt(1, idBuscado);

            int filas = ps4.executeUpdate();

            if (filas > 0) {

                con.commit();

                return "Obra eliminada correctamente.";
            }

            con.rollback();

        } catch (SQLException e) {

            con.rollback();
            return "Error: " + e.getMessage();
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "Obra no encontrada.";
}
    public static ArrayList<Obra> listarObras() {

        ArrayList<Obra> lista = new ArrayList<>();

        String sql = "SELECT o.*, p.duracion, s.temporadas, s.episodios " + "FROM obra o " + "LEFT JOIN pelicula p ON o.id_obra = p.id_obra " 
                    + "LEFT JOIN serie s ON o.id_obra = s.id_obra";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
            return lista;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Obra obra;

                if (rs.getString("tipo_obra").equals("Pelicula")) {

                    obra = new Pelicula(
                            rs.getInt("id_obra"),
                            rs.getString("nombre"),
                            rs.getInt("anio"),
                            rs.getString("genero"),
                            rs.getInt("duracion")
                    );

                } else {

                    obra = new Serie(
                            rs.getInt("id_obra"),
                            rs.getString("nombre"),
                           rs.getInt("anio"),
                            rs.getString("genero"),
                            rs.getInt("temporadas"),
                            rs.getInt("episodios")
                    );
                }

                lista.add(obra);
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }

        return lista;
    }
    public static ArrayList<Obra> listarObras(String tipo) {
        
        ArrayList<Obra> lista = new ArrayList<>();
        
        for (Obra o : listarObras()) {
            
            if (o.getTipoObra().equalsIgnoreCase(tipo)) {
            lista.add(o);
            }
        }

        return lista;
    }

}
    
