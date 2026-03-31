/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import listas.ListaEnlazada;

/**
 *
 * @author damia
 */
public interface IListaEnlazada {
    
    /**
     * Comprueba si la lista está vacía
     * @return 
     */
    public abstract boolean esVacia();
    /**
     * Inserta un nodo al comienzo de la lista
     *  
     * @param x
     */
    public abstract void insertarAlInicio(int x);
    /**
     * Inserta un nodo al final de la lista
     * @param x
     * @return 
     */
    public abstract void insertarAlFinal(int x);
    /**
     * Recorre los nodos de la Lista y muestra su contenido por pantalla 
     */
    public abstract void mostrar();
    /**
     * Devuelve la cantidad de nodos de la lista
     * @return 
     */
    public abstract int cantidad();
    /**
     * Elimina el primer nodo de la lista 
     */
    public abstract void borrarPrimero();
    /**
     * Elimina el último nodo de la lista 
     */
    public abstract void borrarUltimo();
    /**
     * Determina si un elemento pertenece a la lista
     * @param buscado
     * @return 
     */
    public abstract boolean pertenece(int buscado);
    /**
     * Elimina todos los nodos que contengan el valor igual a x
     * @param buscado 
     */
    public abstract void borrarConValor(int buscado);
    /**
     * Devuelve el contenido del nodo en la posición posicion
     * @param posicion
     * @return 
     */
    public abstract int valorEnPosicion(int posicion);
    /**
     * Inserta un nodo en la posición posición con valor valor
     * @param valor
     * @param posicion 
     */
    public abstract void insertarEnPosicion(int valor, int posicion);
    
}
