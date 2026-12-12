/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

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
}
