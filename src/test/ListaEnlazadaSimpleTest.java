package test;

import estructuras.enlazadas.simple.ListaEnlazadaSimple;
import estructuras.enlazadas.simple.NodoClaveValor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ListaEnlazadaSimpleTest {

    @Test
    void insertarObtenerUno(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        NodoClaveValor<Integer,String> nodo = new NodoClaveValor<>(1, "test");
        assertEquals(1,lista.insertar(nodo));
        assertEquals("test", lista.buscar(1));
    }

    @Test
    void insertarObtenerUVarios(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        NodoClaveValor<Integer,String> nodo1 = new NodoClaveValor<>(1,"A");
        NodoClaveValor<Integer,String> nodo2 = new NodoClaveValor<>(2,"B");
        NodoClaveValor<Integer,String> nodo3 = new NodoClaveValor<>(3,"C");
        assertEquals(1,lista.insertar(nodo1));
        assertEquals(1,lista.insertar(nodo2));
        assertEquals(1,lista.insertar(nodo3));
        assertEquals("A", lista.buscar(1));
        assertEquals("B", lista.buscar(2));
        assertEquals("C", lista.buscar(3));
    }

    @Test
    void buscarInexistente(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        NodoClaveValor<Integer,String> nodo1 = new NodoClaveValor<>(1,"A");
        NodoClaveValor<Integer,String> nodo2 = new NodoClaveValor<>(2,"B");
        assertEquals(1,lista.insertar(nodo1));
        assertEquals(1,lista.insertar(nodo2));
        assertNull(lista.buscar(99));
    }

    @Test
    void buscarListaVacia(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        assertNull(lista.buscar(1));
    }

    @Test
    void insercionDuplicado(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        NodoClaveValor<Integer,String> nodo1 = new NodoClaveValor<>(1,"A");
        assertEquals(1,lista.insertar(nodo1));
        assertEquals("A",lista.buscar(1));
        NodoClaveValor<Integer,String> nodo2 = new NodoClaveValor<>(1,"B");
        assertEquals(0,lista.insertar(nodo2));
        assertEquals("B",lista.buscar(1));
        assertEquals(1,lista.recorrer().length);
    }

    @Test
    void recorrerListaVacia(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        assertEquals(0,lista.recorrer().length);
    }

    @Test
    void recorrerVarios(){
        ListaEnlazadaSimple<Integer,String> lista = new ListaEnlazadaSimple<>();
        NodoClaveValor<Integer,String> nodo1 = new NodoClaveValor<>(1,"A");
        NodoClaveValor<Integer,String> nodo2 = new NodoClaveValor<>(2,"B");
        NodoClaveValor<Integer,String> nodo3 = new NodoClaveValor<>(3,"C");
        lista.insertar(nodo1);
        lista.insertar(nodo2);
        lista.insertar(nodo3);
        NodoClaveValor<Integer,String>[] output = lista.recorrer();
        assertEquals(3,output.length);
        assertEquals(nodo1.getClave(),output[0].getClave());
        assertEquals(nodo2.getClave(),output[1].getClave());
        assertEquals(nodo3.getClave(),output[2].getClave());
        assertEquals(nodo1.getValor(),output[0].getValor());
        assertEquals(nodo2.getValor(),output[1].getValor());
        assertEquals(nodo3.getValor(),output[2].getValor());
    }
}