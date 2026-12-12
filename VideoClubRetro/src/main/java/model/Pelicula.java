/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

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
}
