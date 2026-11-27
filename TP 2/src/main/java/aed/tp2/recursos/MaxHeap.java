package aed.tp2.recursos;

import aed.tp2.Handle;
import java.util.ArrayList;

public class MaxHeap <T extends Comparable<T>> {

    public class HandleImpl implements Handle<T>, Comparable<HandleImpl> {
        private T valor;
        private int pos;
        
        private HandleImpl(T valor, int pos) {
            this.valor = valor;                            // O(1)
            this.pos = pos;                                 
        }
        
        @Override
        public T valor() {
            return this.valor;
        }

        @Override
        public void eliminar() {
            int i = this.pos;
            int ultimo = tamaño() -1;
            
            if (i == ultimo) {
                MaxHeap.this.heap.remove(ultimo);            // O(1)
                this.pos = -1;
            } else {
                swap(i, ultimo);
                MaxHeap.this.heap.remove(ultimo);         // O(1)
                this.pos = -1;
                siftUp(i);                                  // O(log n)
                siftDown(i);                                 // O(log n)
            }
        }

        @Override
        public void modificar(T nuevoValor) {
            T viejoValor = this.valor;
            this.valor = nuevoValor;
            int i = this.pos;
            
            int comp = nuevoValor.compareTo(viejoValor);        // O(1)
            if (comp > 0) {
                siftUp(i);                                // O(log n)
            } else if (comp < 0) {
                siftDown(i);                                // O(log n)
            } else {                                                // O(2 log n) = O(log n)
                // anti aliasing si son iguales (comp == 0), por las dudas chequeamos para arriba y para abajo
                siftUp(i);
                siftDown(this.pos);
            }
        }

        @Override
        public boolean equals(Handle<T> h) {
            return this.valor.equals(h.valor());
        }
        
        @Override
        public int compareTo(HandleImpl otro) {
            return this.valor.compareTo(otro.valor);            // O(1)
        }
    }

    private ArrayList<HandleImpl> heap;
    

    public MaxHeap() {
        this.heap = new ArrayList<>();                    // O(1)
    }
    
    public int tamaño() {
        return this.heap.size();                            // O(1)
    }
    
    public boolean esVacio() {
        return this.heap.isEmpty();                            // O(1)
    }
    
    public Handle<T> maximo() {                                    // O(1)
        if (!esVacio()) {
            return this.heap.get(0);                            // O(1)
        }
        return null;
    }

    

    public Handle<T> encolar(T elem) {
        HandleImpl nuevo = new HandleImpl(elem, this.heap.size());        // O(1)
        this.heap.add(nuevo);                                           // O(1) amortizado
        siftUp(nuevo.pos);                                              // O(log n)
        return nuevo;                                                    // O(1)
    }
    
    public T desencolar() {
        Handle<T> maximo = maximo();
        T valor = maximo.valor();
        maximo.eliminar();                        // O(log n)
        return valor;
    }
    
    public void borrar(Handle<T> h) {
            h.eliminar();
    }
    

    public void modificarPrioridad(Handle<T> h, T nuevoValor) {
            h.modificar(nuevoValor);
    }

    private int padre(int i) {                    // O(1)
        return (i-1)/2;
    }
    
    private int hijoIzq(int i) {                    // O(1)
        return 2*i +1;
    }
    
    private int hijoDer(int i) {                // O(1)
        return 2*i + 2;
    }
    
    private int comparar(int i, int j) {
        return this.heap.get(i).compareTo(this.heap.get(j));        // O(1)
    }
    
    private void swap(int i, int j) {            // O(1)
        HandleImpl hI = this.heap.get(i);
        HandleImpl hJ = this.heap.get(j);
        
        this.heap.set(i, hJ);
        this.heap.set(j, hI);
        
        hI.pos = j;
        hJ.pos = i;
    }
    
    private void siftUp(int i) {
        while (i > 0 && comparar(i, padre(i)) > 0) {     // log n veces (O (log n))
            swap(i, padre(i));                              // O(1)
            i = padre(i);                                     // O(1)
        }
    }
    
    private void siftDown(int i) {
        boolean seCumpleHeap = false;
        while (hijoIzq(i) < this.heap.size() && !seCumpleHeap) {    // O(log n) (a lo sumo log n veces operaciones O(1))
            int izq = hijoIzq(i);
            int der = hijoDer(i);
            int mayor = izq;
            
            if (der < this.heap.size() && comparar(der,izq) > 0) {
                mayor = der;
            }
            
            if (comparar(i, mayor) < 0) {
                swap(i, mayor);
                i = mayor;
            } else {
                seCumpleHeap = true;
            }
        }
    }
}