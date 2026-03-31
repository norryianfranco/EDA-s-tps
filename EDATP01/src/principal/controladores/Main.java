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
        le.mostrar();
        System.out.println("============================");
        System.out.println(le.esVacia());
        System.out.println(le.cantidad());
        System.out.println("============================");
        le.borrarPrimero();
        le.mostrar();
        System.out.println("============================");
        System.out.println(le.pertenece(11));
        System.out.println(le.pertenece(99));
        System.out.println("============================");
        le.borrarConValor(6);
        le.mostrar();
        System.out.println("============================");
        System.out.println(le.valorEnPosicion(1));
        System.out.println("============================");
        le.insertarEnPosicion(20, 4);
        le.mostrar();
    }
    
}
