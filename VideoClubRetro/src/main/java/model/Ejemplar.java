/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author torao
 */
public class Ejemplar {
    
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
    public String toString() {
        return obra.getNombre() + " - " + formato.getNombre_formato();
    } 
}
