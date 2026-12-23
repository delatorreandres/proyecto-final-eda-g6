package test;

import estructuras.enlazadas.circular.ListaEnlazadaCircular;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ListaEnlazadaCircularTest {

    @Test
    void constructorUnElemento() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        assertEquals("A", l.actual());
        assertEquals(1, l.getSize());
    }

    @Test
    void siguienteConUnElementoVuelveAlMismo() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        assertEquals("A", l.siguiente());
        assertEquals("A", l.siguiente());
    }

    @Test
    void insertarAumentaSize() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        l.insertar("B");
        l.insertar("C");
        assertEquals(3, l.getSize());
    }

    @Test
    void ultimoInsertadoEsElSiguiente() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        l.insertar("B");
        l.insertar("C");
        assertEquals("C", l.siguiente());  // último insertado
        assertEquals("B", l.siguiente());
        assertEquals("A", l.siguiente());
    }

    @Test
    void roundRobinVuelveAlInicio() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        l.insertar("B");
        l.insertar("C");
        assertEquals("C", l.siguiente());
        assertEquals("B", l.siguiente());
        assertEquals("A", l.siguiente());
        assertEquals("C", l.siguiente());
        assertEquals("B", l.siguiente());
    }

    @Test
    void actualNoAvanza() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        l.insertar("B");
        assertEquals("A", l.actual());
        assertEquals("A", l.actual());
    }

    @Test
    void siguienteTrasInsertarConCursorMovido() {
        ListaEnlazadaCircular<String> l = new ListaEnlazadaCircular<>("A");
        l.insertar("B");
        l.siguiente();               // cursor en B
        l.insertar("C");             // C después de B → B→C→A
        assertEquals("C", l.siguiente());
        assertEquals("A", l.siguiente());
        assertEquals("B", l.siguiente());
    }
}