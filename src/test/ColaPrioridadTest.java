package test;

import estructuras.enlazadas.colas.ColaPrioridad;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ColaPrioridadTest {

    @Test
    void encolarUnoDesencolar() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        assertEquals("A", c.desencolar());
    }

    @Test
    void desencolarVaciaDevuelveNull() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        assertNull(c.desencolar());
    }

    @Test
    void mayorPrioridadSalePrimero() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("baja", 1);
        c.encolar("alta", 10);
        c.encolar("media", 5);
        assertEquals("alta", c.desencolar());
        assertEquals("media", c.desencolar());
        assertEquals("baja", c.desencolar());
    }

    @Test
    void igualPrioridadEsFIFO() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        c.encolar("B", 5);
        c.encolar("C", 5);
        assertEquals("A", c.desencolar());
        assertEquals("B", c.desencolar());
        assertEquals("C", c.desencolar());
    }

    @Test
    void prioridadIntercaladaMantieneOrden() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        c.encolar("B", 1);
        c.encolar("C", 10);
        c.encolar("D", 5);
        assertEquals("C", c.desencolar());   // 10
        assertEquals("A", c.desencolar());   // 5, primero llegado
        assertEquals("D", c.desencolar());   // 5, segundo
        assertEquals("B", c.desencolar());   // 1
    }

    @Test
    void verSiguienteNoDesencola() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        assertEquals("A", c.verSiguiente());
        assertEquals("A", c.desencolar());
        assertNull(c.desencolar());
    }

    @Test
    void verSiguienteEnVaciaDevuelveNull() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        assertNull(c.verSiguiente());
    }

    @Test
    void encolarDespuesDeVaciar() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        c.desencolar();
        c.encolar("B", 5);
        assertEquals("B", c.desencolar());
        assertNull(c.desencolar());
    }

    @Test
    void prioridadesNegativasYMayores() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("neg", -1);
        c.encolar("cero", 0);
        c.encolar("alto", 100);
        assertEquals("alto", c.desencolar());
        assertEquals("cero", c.desencolar());
        assertEquals("neg", c.desencolar());
    }

    @Test
    void posicionEnVaciaEsCero() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        assertEquals(0, c.posicion("A"));
    }

    @Test
    void posicionUnicoElementoEsUno() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        assertEquals(1, c.posicion("A"));
    }

    @Test
    void posicionNoEncontradoEsCero() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        c.encolar("B", 3);
        assertEquals(0, c.posicion("Z"));
    }

    @Test
    void posicionVariosPorPrioridad() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 10);
        c.encolar("B", 5);
        c.encolar("C", 1);
        assertEquals(1, c.posicion("A"));
        assertEquals(2, c.posicion("B"));
        assertEquals(3, c.posicion("C"));
    }

    @Test
    void posicionCambiaTrasDesencolar() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 10);
        c.encolar("B", 5);
        c.desencolar(); // saca A
        assertEquals(1, c.posicion("B"));
    }

    @Test
    void posicionFIFOEntreIgualPrioridad() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("A", 5);
        c.encolar("B", 5);
        c.encolar("C", 5);
        assertEquals(1, c.posicion("A"));
        assertEquals(2, c.posicion("B"));
        assertEquals(3, c.posicion("C"));
    }

    @Test
    void posicionTrasEncolarNuevaPrioritaria() {
        ColaPrioridad<String> c = new ColaPrioridad<>();
        c.encolar("B", 5);
        c.encolar("C", 1);
        c.encolar("A", 10); // se cuela al frente
        assertEquals(1, c.posicion("A"));
        assertEquals(2, c.posicion("B"));
        assertEquals(3, c.posicion("C"));
    }
}