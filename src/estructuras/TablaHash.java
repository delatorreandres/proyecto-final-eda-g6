package estructuras;

import estructuras.enlazadas.simple.ListaEnlazadaSimple;
import estructuras.enlazadas.simple.NodoClaveValor;

public class TablaHash <K,V>{

    private int capacidad;
    private int size;
    private ListaEnlazadaSimple<K,V>[] buckets;

    public TablaHash() {
        //inicio en 8 buckets por defecto
        this.capacidad = 8;
        this.size = 0;
        this.buckets = (ListaEnlazadaSimple<K, V>[]) new ListaEnlazadaSimple[capacidad];
    }

    private int funcionHash (K clave, int capacidad){
        return Math.floorMod(clave.hashCode(), capacidad);
    }

    public void insertar(K nuevaClave, V nuevoValor){
        if (nuevaClave == null) throw new IllegalArgumentException("Clave nula");
        if ((double) size /capacidad > 0.75){
            reHash();
        }
        insertar(nuevaClave,nuevoValor,buckets, capacidad);
    }

    private void insertar(K clave, V valor, ListaEnlazadaSimple<K,V>[] tabla, int capacidad){
        NodoClaveValor<K,V> nuevoNodo = new NodoClaveValor<>(clave, valor);
        int index = funcionHash(clave, capacidad);
        if (tabla[index] == null) tabla[index] = new ListaEnlazadaSimple<>();
        if (tabla[index].insertar(nuevoNodo) == 1) size++;
    }

    private void reHash (){
        size = 0;
        ListaEnlazadaSimple<K,V>[] prevTable = buckets;
        int prevCapacidad = capacidad;
        int newCapacidad = capacidad*2;
        ListaEnlazadaSimple<K,V>[] newTable = (ListaEnlazadaSimple<K, V>[]) new ListaEnlazadaSimple[newCapacidad];

        for (int i = 0; i < prevCapacidad; i++) {
            ListaEnlazadaSimple<K,V> item = prevTable[i];
            if (item==null) continue;
            NodoClaveValor<K,V> [] nodos = item.recorrer();
            for (NodoClaveValor<K, V> nodo : nodos) {
                insertar(nodo.getClave(), nodo.getValor(), newTable, newCapacidad);
            }
        }

        buckets = newTable;
        capacidad = newCapacidad;
    }

    public V buscar (K clave){
        if (clave == null) throw new IllegalArgumentException("Clave vacía");
        var bucket = buckets[funcionHash(clave,capacidad)];
        if (bucket == null) return null;
        return bucket.buscar(clave);
    }

    public int getSize() {
        return size;
    }
}
