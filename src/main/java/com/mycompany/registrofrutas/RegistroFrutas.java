/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrofrutas;

/**
 *
 * @author Admin
 */
import java.util.ArrayList;
import java.util.List;

public class RegistroFrutas {

    public static void main(String[] args) {
        
        List<String> frutas = new ArrayList<>();
        
        frutas.add("Manzana");
        frutas.add("Fresa");
        frutas.add("Pera");
        frutas.add("Uva");
        
        System.out.println("Lista original: " + frutas);
        
        frutas.remove("Fresa");
        System.out.println("Se ha eliminado Fresa.");
        
        System.out.println("\n----Inventario de Frutas Actualizado----");
        for (String fruta : frutas){
            System.out.println("- " + fruta);
        }
    }
}
