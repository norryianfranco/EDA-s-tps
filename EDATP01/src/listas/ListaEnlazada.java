/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listas;

import interfaces.IListaEnlazada;

/**
 *
 * @author damia
 */
public class ListaEnlazada implements IListaEnlazada{
    private Nodo nodoPrimero;
    private static ListaEnlazada instancia;
    
    /**
     * Instancia y devuelve una lista vacía
     * @return 
     */
    public static ListaEnlazada crearLista() {
        if (instancia == null) {
            instancia = new ListaEnlazada();
        }
        return instancia;
    }

    public Nodo getNodoPrimero() {
        return nodoPrimero;
    }

    public void setNodoPrimero(Nodo nodoPrimero) {
        this.nodoPrimero = nodoPrimero;
    }
    
    @Override
    public boolean esVacia() {
        return (nodoPrimero == null);
    }

    
    @Override
    public void insertarAlInicio(int x) {
        Nodo aux;
        aux = new Nodo(x);
        aux.setNodoSiguiente(this.nodoPrimero);
        this.nodoPrimero = aux;
    }

   
    @Override
    public void insertarAlFinal(int x) {
        Nodo aux, aux2 = this.nodoPrimero;
        aux = new Nodo(x);
        while(aux2.getNodoSiguiente() != null){
            aux2 = aux2.getNodoSiguiente();
        }
        aux2.setNodoSiguiente(aux);
    }

   
    @Override
    public void mostrar() {
        Nodo aux = this.nodoPrimero;
        if (!this.esVacia()) {
            do {
                System.out.println(aux.getNumero());
                aux = aux.getNodoSiguiente();
            } while (aux != null);
        }
    }

    
    @Override
    public int cantidad() {
        Nodo aux = this.nodoPrimero;
        int cantidad = 0;
        if (this.esVacia()) {
            return 0;
        }
        
        do {
            cantidad++;
            aux = aux.getNodoSiguiente();
        } while (aux != null);
        
        return cantidad;
    }

   
    @Override
    public void borrarPrimero() {
        Nodo aux = this.nodoPrimero;
        if (this.cantidad() != 1) {
            this.nodoPrimero = aux.nodoSiguiente;
        } else {
            this.nodoPrimero = null;
        }
        
    }

    
    @Override
    public void borrarUltimo() {
        Nodo aux = this.nodoPrimero;
        if (this.cantidad() == 1) {
            this.nodoPrimero = null;
        } else {
            while (aux.getNodoSiguiente().getNodoSiguiente() != null){
                aux = aux.getNodoSiguiente(); 
            }
            aux.setNodoSiguiente(null);
        }
        
        
    }

    
    @Override
    public boolean pertenece(int buscado) {
        Nodo aux = this.nodoPrimero;
        do {
            if (aux.getNumero() == buscado) {
                return true;
            }
            aux = aux.getNodoSiguiente();
        } while (aux != null);
        return false;
    }

   
    @Override
    public void borrarConValor(int buscado) {
        Nodo aux = this.nodoPrimero;
        if (this.pertenece(buscado)) {
            if (this.cantidad() == 1 && this.nodoPrimero.getNumero() == buscado) {
                this.nodoPrimero = null;
            } else {
                do {
                    if (aux.getNodoSiguiente().getNumero() == buscado) {
                        if (aux.getNodoSiguiente().getNodoSiguiente() != null) {
                            aux.setNodoSiguiente(aux.getNodoSiguiente().getNodoSiguiente());
                            break;
                        } else {
                            aux.setNodoSiguiente(null);
                            break;
                        }
                    }
                    aux = aux.getNodoSiguiente();
                } while (aux != null);
            }
        }    
    }

  
    @Override
    public int valorEnPosicion(int posicion) {
        Nodo aux = this.nodoPrimero;
        if (posicion > this.cantidad() || posicion <= 0) {
            return -1;
        } else {
            for (int i = 1; i < posicion; i++) {
                aux = aux.getNodoSiguiente();
            }
            return aux.getNumero();
        }
    }

    @Override
    public void insertarEnPosicion(int valor, int posicion) {
        Nodo aux = this.nodoPrimero;
        Nodo nuevo = new Nodo(valor);
        if (posicion <= this.cantidad() && posicion > 0) {
            if (posicion == 1) {
                this.nodoPrimero = nuevo;
                nuevo.setNodoSiguiente(aux);
            } else {
                for (int i = 1; i < (posicion - 1); i++) {
                    aux = aux.getNodoSiguiente();
                }
                if (aux.getNodoSiguiente().getNodoSiguiente() == null) {
                    aux = aux.getNodoSiguiente();
                    aux.setNodoSiguiente(nuevo);
                } else {
                    nuevo.setNodoSiguiente(aux.getNodoSiguiente());
                    aux.setNodoSiguiente(nuevo);
                }
            }
        }
    }
    
    public int Mayor(){
        Nodo n = this.nodoPrimero;
        int mayor = 0;
        return MayorRecursiva(mayor, n);
    }
    
    private int MayorRecursiva(int mayor, Nodo n){
        if (n == this.nodoPrimero) {
            mayor = n.getNumero();
            return  MayorRecursiva(mayor, n.getNodoSiguiente());
        } else {
            if (n == null) {
                return mayor;
            } else {
                if (mayor >= n.getNumero()) {
                    return MayorRecursiva(mayor, n.getNodoSiguiente());
                } else {
                    mayor = n.getNumero();
                    return  MayorRecursiva(mayor, n.getNodoSiguiente());
                }
            }
        }
    }

    private ListaEnlazada() {
        this.nodoPrimero = null;
    }
    
    public class Nodo {
        private int numero;
        private Nodo nodoSiguiente;

        public int getNumero() {
            return numero;
        }

        public Nodo getNodoSiguiente() {
            return nodoSiguiente;
        }

        public void setNumero(int numero) {
            this.numero = numero;
        }

        public void setNodoSiguiente(Nodo nodoSiguiente) {
            this.nodoSiguiente = nodoSiguiente;
        }

        public Nodo(int numero) {
            this.numero = numero;
            this.nodoSiguiente = null;
        }
    }
}
