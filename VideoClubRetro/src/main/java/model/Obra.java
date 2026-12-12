/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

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
    
}
