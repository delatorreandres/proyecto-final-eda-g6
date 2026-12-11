package test;

import estructuras.ArregloDinamico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArregloDinamicoTest {

    @Test
    void insertarObtenerUno() {
        ArregloDinamico<String> arr = new ArregloDinamico<>(2);
        String prueba = "esperado";
        arr.insertar(prueba);
        assertEquals(prueba,arr.obtener(0));
    }

    @Test
    void insertarObtenerVarios() {
        ArregloDinamico<String> arr = new ArregloDinamico<>(4);
        String[] prueba = {"exp1","exp2","exp3"};
        arr.insertar(prueba[0]);
        arr.insertar(prueba[1]);
        arr.insertar(prueba[2]);
        assertEquals(prueba[0],arr.obtener(0));
        assertEquals(prueba[1],arr.obtener(1));
        assertEquals(prueba[2],arr.obtener(2));
    }

    @Test
    void size(){
        ArregloDinamico<String> arr = new ArregloDinamico<>(3);
        assertEquals(0,arr.getSize());
        arr.insertar("test1");
        assertEquals(1, arr.getSize());
        arr.insertar("test2");
        assertEquals(2, arr.getSize());
        arr.insertar("test3");
        assertEquals(3, arr.getSize());
    }

    @Test
    void redimension(){
        ArregloDinamico<String> arr = new ArregloDinamico<>(2);
        String[] prueba = {"exp1","exp2","exp3"};
        arr.insertar(prueba[0]);
        arr.insertar(prueba[1]);
        arr.insertar(prueba[2]);
        assertEquals(3, arr.getSize());
        assertTrue(arr.getCapacidad()>2);
        assertEquals(prueba[0],arr.obtener(0));
        assertEquals(prueba[1],arr.obtener(1));
        assertEquals(prueba[2],arr.obtener(2));
    }

    @Test
    void obtenerFueraRango(){
        ArregloDinamico<String> arr = new ArregloDinamico<>(2);
        String[] prueba = {"exp1","exp2","exp3"};
        arr.insertar(prueba[0]);
        arr.insertar(prueba[1]);
        arr.insertar(prueba[2]);
        assertNull(arr.obtener(-1));
        assertNull(arr.obtener(arr.getSize()));
        assertNull(arr.obtener(100));
    }

    @Test
    void noParam(){
        ArregloDinamico<String> arr = new ArregloDinamico<>();
        String prueba = "esperado";
        arr.insertar(prueba);
        assertEquals(prueba,arr.obtener(0));
    }
}