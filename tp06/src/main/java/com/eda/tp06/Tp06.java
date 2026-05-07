/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.eda.tp06;

/**
 *
 * @author estudiante
 */
public class Tp06 {

    public static void main(String[] args) {
        Fila fila = Fila.filaVacia();
        Nodo n1 = new Nodo(1);
        Nodo n2 = new Nodo(2);
        Nodo n3 = new Nodo(3);
        Nodo n4 = new Nodo(4);
        fila.enFila(n1);
        fila.enFila(n2);
        fila.enFila(n3);
        fila.enFila(n4);
//        fila.mostrar(fila);
//        System.out.println(fila.getNodoPrimero().getItem());
//        System.out.println(fila.getNodoFinal().getItem());
        fila.reenfilar();
        fila.mostrar(fila);
    }
}
