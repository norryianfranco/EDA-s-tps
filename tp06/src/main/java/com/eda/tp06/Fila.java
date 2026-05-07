/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eda.tp06;

/**
 *
 * @author estudiante
 */
public class Fila {
    private Nodo nodoPrimero;
    private Nodo nodoFinal;
    private int tamaño = 0;

    public Nodo getNodoFinal() {
        return nodoFinal;
    }

    public void setNodoFinal(Nodo nodoFinal) {
        this.nodoFinal = nodoFinal;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
    }
    
    public Nodo getNodoPrimero() {
        return nodoPrimero;
    }

    public void setNodoPrimero(Nodo nodoPrimero) {
        this.nodoPrimero = nodoPrimero;
    }
    
    public static Fila filaVacia(){
        return new Fila();
    }
    
    public boolean esFilaVacia(){
        return this.nodoPrimero == null && this.nodoFinal == null;
    }
    
    public Fila enFila(Nodo n){
        if (this.esFilaVacia()) {
            this.nodoPrimero = n;
            this.nodoFinal = n;
            tamaño++;
        } else {
            this.nodoFinal.setNodoSiguiente(n);
            this.nodoFinal = n;
            tamaño++;
        }
        return this;
    }
    
    public void mostrar(Fila fila){
        Nodo aux = this.nodoPrimero;
        while(aux != null){
            System.out.println(aux.getItem());
            aux = aux.getNodoSiguiente();
        }
    }

    public Fila deFila(){
        if (!this.esFilaVacia()) {
            this.nodoPrimero = this.nodoPrimero.getNodoSiguiente();
            this.tamaño--;
        }
        return this;
    }
    
    public Nodo frente(){
        return this.nodoPrimero;
    }
   
    public Nodo ultimo(){
        return this.nodoFinal;
    }
    
    public Fila reenfilar(){
        if (!this.esFilaVacia()) {
            Nodo aux = this.nodoPrimero;
            while(aux.getNodoSiguiente().getNodoSiguiente() != null){
                aux = aux.getNodoSiguiente();
            }
            this.nodoFinal.setNodoSiguiente(this.nodoPrimero);
            aux.setNodoSiguiente(null);
            this.nodoPrimero = this.nodoFinal;
            this.nodoFinal = aux;
        }
        return this;
    }
    
    private Fila() {
        this.nodoPrimero = null;
        this.nodoFinal = null;
    }
    
    
}
