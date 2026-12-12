/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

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
}
