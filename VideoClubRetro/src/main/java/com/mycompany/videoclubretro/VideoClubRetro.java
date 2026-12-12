/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.videoclubretro;

import java.sql.SQLException;
import model.Obra;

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
