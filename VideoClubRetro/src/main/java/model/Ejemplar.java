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
public class Ejemplar implements Arrendable {
    
    private int id_ejemplar;
    private Obra obra;
    private Formato formato;
    private String estado;

    public Ejemplar(int id_ejemplar, Obra obra,
                    Formato formato, String estado) {

        this.id_ejemplar = id_ejemplar;
        this.obra = obra;
        this.formato = formato;
        this.estado = estado;
    }

    public int getId_ejemplar() {
        return id_ejemplar;
    }

    public void setId_ejemplar(int id_ejemplar) {
        this.id_ejemplar = id_ejemplar;
    }

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }

    public Formato getFormato() {
        return formato;
    }

    public void setFormato(Formato formato) {
        this.formato = formato;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    @Override
    public boolean puedeArrendar() {
        return estado.equalsIgnoreCase("Disponible");
    }

    @Override
    public boolean puedeDevolver() {
        return estado.equalsIgnoreCase("Arrendado");
    }

    @Override
    public String toString() {
        return obra.getNombre() + " - " + formato.getNombre_formato();
    } 
    
    public static ArrayList<Ejemplar> listarEjemplares() {

    ArrayList<Ejemplar> lista = new ArrayList<>();

    String sql = "SELECT e.id_ejemplar, e.estado, "
               + "o.id_obra, o.nombre, o.anio, o.genero, o.tipo_obra, "
               + "f.id_formato, f.nombre_formato, "
               + "p.duracion, s.temporadas, s.episodios "
               + "FROM ejemplar e "
               + "JOIN obra o ON e.id_obra = o.id_obra "
               + "JOIN formato f ON e.id_formato = f.id_formato "
               + "LEFT JOIN pelicula p ON o.id_obra = p.id_obra "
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

            Formato formato = new Formato(
                    rs.getInt("id_formato"),
                    rs.getString("nombre_formato")
            );

            Ejemplar ejemplar = new Ejemplar(
                    rs.getInt("id_ejemplar"),
                    obra,
                    formato,
                    rs.getString("estado")
            );

            lista.add(ejemplar);
        }

    } catch (SQLException e) {

        System.out.println(e.getMessage());
    }

    return lista;
}
    public static String insertEjemplar(int id_obra, int id_formato) {

    String sql = "INSERT INTO ejemplar (id_obra, id_formato, estado) " + "VALUES (?, ?, ?)";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id_obra);
        ps.setInt(2, id_formato);
        ps.setString(3, "Disponible");

        int filas = ps.executeUpdate();

        if (filas > 0) {
            return "Ejemplar registrado correctamente.";
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "No se pudo registrar el ejemplar.";
}
    public static String actualizarEjemplar(int id, int id_obra,
                                       int id_formato) {

    String sql = "UPDATE ejemplar SET id_obra = ?, " + "id_formato = ? WHERE id_ejemplar = ? " + "AND estado = 'Disponible'";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id_obra);
        ps.setInt(2, id_formato);
        ps.setInt(3, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            return "Ejemplar actualizado correctamente.";
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "Ejemplar no encontrado o arrendado.";
}
    public static String borraPorId(int idBuscado) {

    String sql = "DELETE FROM ejemplar WHERE id_ejemplar = ? "
               + "AND estado = 'Disponible'";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, idBuscado);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            return "Ejemplar eliminado correctamente.";
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "Ejemplar no encontrado o arrendado.";
}
    public static String arrendarEjemplar(int id) {

    String sql = "UPDATE ejemplar SET estado = 'Arrendado' " + "WHERE id_ejemplar = ? AND estado = 'Disponible'";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            return "Ejemplar arrendado correctamente.";
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "Ejemplar no encontrado o ya arrendado.";
}
    public static String devolverEjemplar(int id) {

    String sql = "UPDATE ejemplar SET estado = 'Disponible' "
               + "WHERE id_ejemplar = ? AND estado = 'Arrendado'";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            return "Error de conexion.";
        }

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            return "Ejemplar devuelto correctamente.";
        }

    } catch (SQLException e) {

        return "Error: " + e.getMessage();
    }

    return "Ejemplar no encontrado o ya disponible.";
}
}
