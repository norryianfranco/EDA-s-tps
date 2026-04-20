package principal.controladores;

import listas.ListaEnlazada;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author damia
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ListaEnlazada le = ListaEnlazada.crearLista();
        le.insertarAlInicio(11);
        le.insertarAlFinal(8);
        le.insertarAlInicio(15);
        le.insertarAlFinal(3);
        le.insertarAlInicio(12);
        le.insertarAlFinal(6);
        System.out.println(le.Mayor());
    }
    
}
