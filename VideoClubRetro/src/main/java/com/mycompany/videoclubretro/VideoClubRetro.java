/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.videoclubretro;

import java.sql.SQLException;
import model.Obra;
import model.Formato;
import model.Ejemplar;
import model.Pelicula;
import model.Serie;

/**
 *
 * @author torao
 */
public class VideoClubRetro {
    
     public static void main(String[] args) {
        try {

            Obra.pruebaSelect();

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }
}
