package test;

import estructuras.enlazadas.doble.ListaEnlazadaDoble;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ListaEnlazadaDobleTest {

    @Test
    void insertarInicioYBuscar() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarInicio("A");
        assertEquals("A", l.buscar(s -> s.equals("A")));
        assertEquals(1, l.getSize());
    }

    @Test
    void insertarFinalYBuscar() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("A");
        l.insertarFinal("B");
        l.insertarFinal("C");
        assertEquals("A", l.buscar(s -> s.equals("A")));
        assertEquals("C", l.buscar(s -> s.equals("C")));
        assertEquals(3, l.getSize());
    }

    @Test
    void buscarInexistenteDevuelveNull() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("A");
        assertNull(l.buscar(s -> s.equals("Z")));
    }

    @Test
    void buscarEnListaVaciaDevuelveNull() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        assertNull(l.buscar(s -> true));
    }

    @Test
    void buscarMultiDevuelveTodosLosMatches() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("A");
        l.insertarFinal("AB");
        l.insertarFinal("B");
        l.insertarFinal("AC");
        String[] r = l.buscarMulti(s -> s.startsWith("A"), new String[0]);
        assertEquals(3, r.length);
        assertEquals("A", r[0]);
        assertEquals("AB", r[1]);
        assertEquals("AC", r[2]);
    }

    @Test
    void buscarMultiSinMatchesDevuelveVacio() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("A");
        String[] r = l.buscarMulti(s -> s.equals("Z"), new String[0]);
        assertNotNull(r);
        assertEquals(0, r.length);
    }

    @Test
    void buscarMultiEnListaVaciaDevuelveVacio() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        String[] r = l.buscarMulti(s -> true, new String[0]);
        assertNotNull(r);
        assertEquals(0, r.length);
    }

    @Test
    void filtroNullEnBuscarLanzaExcepcion() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("A");
        assertThrows(NullPointerException.class, () -> l.buscar(null));
    }

    @Test
    void filtroNullEnBuscarMultiLanzaExcepcion() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("A");
        assertThrows(NullPointerException.class, () -> l.buscarMulti(null, new String[0]));
    }

    @Test
    void insertarInicioYFinalMantieneSize() {
        ListaEnlazadaDoble<String> l = new ListaEnlazadaDoble<>();
        l.insertarFinal("B");
        l.insertarInicio("A");
        l.insertarFinal("C");
        assertEquals(3, l.getSize());
        assertEquals("A", l.buscar(s -> s.equals("A")));
        assertEquals("B", l.buscar(s -> s.equals("B")));
        assertEquals("C", l.buscar(s -> s.equals("C")));
    }

}