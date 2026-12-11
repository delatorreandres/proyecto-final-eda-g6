package test;

import estructuras.TablaHash;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TablaHashTest {

    @Test
    void insertarBuscar() {
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        tablaHash.insertar(1,"A");
        assertEquals("A",tablaHash.buscar(1));
    }

    @Test
    void insertarBuscarVarios() {
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        tablaHash.insertar(1,"A");
        tablaHash.insertar(2,"B");
        tablaHash.insertar(3,"C");
        assertEquals("A",tablaHash.buscar(1));
        assertEquals("B",tablaHash.buscar(2));
        assertEquals("C",tablaHash.buscar(3));
        assertEquals(3,tablaHash.getSize());
    }

    @Test
    void buscarInexistenteVacio(){
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        assertNull(tablaHash.buscar(1));
    }

    @Test
    void buscarInexistente(){
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        tablaHash.insertar(1,"A");
        assertNull(tablaHash.buscar(99));
    }

    @Test
    void colisionCapInicio8(){
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        //capacidad inicial 8
        tablaHash.insertar(1,"A");
        tablaHash.insertar(9,"B");
        assertEquals("A",tablaHash.buscar(1));
        assertEquals("B",tablaHash.buscar(9));
    }

    @Test
    void reHashCapInicio8(){
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        //capacidad inicial 8
        tablaHash.insertar(1,"A");
        tablaHash.insertar(2,"B");
        tablaHash.insertar(3,"C");
        tablaHash.insertar(4,"D");
        tablaHash.insertar(5,"E");
        tablaHash.insertar(6,"F");
        tablaHash.insertar(7,"G");
        tablaHash.insertar(8,"H");
        tablaHash.insertar(9,"I");

        assertEquals("A",tablaHash.buscar(1));
        assertEquals("B",tablaHash.buscar(2));
        assertEquals("C",tablaHash.buscar(3));
        assertEquals("D",tablaHash.buscar(4));
        assertEquals("E",tablaHash.buscar(5));
        assertEquals("F",tablaHash.buscar(6));
        assertEquals("G",tablaHash.buscar(7));
        assertEquals("H",tablaHash.buscar(8));
        assertEquals("I",tablaHash.buscar(9));

        assertEquals(9,tablaHash.getSize());
    }

    @Test
    void claveDuplicada(){
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        tablaHash.insertar(1,"A");
        tablaHash.insertar(1,"B");
        assertEquals("B",tablaHash.buscar(1));
        assertEquals(1,tablaHash.getSize());
    }

    @Test
    void insertarNull() {
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        assertThrows(IllegalArgumentException.class,()-> tablaHash.insertar(null,"A"));
    }

    @Test
    void buscarNull() {
        TablaHash<Integer,String> tablaHash = new TablaHash<>();
        assertThrows(IllegalArgumentException.class,()-> tablaHash.buscar(null));
    }
}