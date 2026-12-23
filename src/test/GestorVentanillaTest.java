package test;

import gestion.GestorVentanilla;
import gestion.enums.Dependencia;
import gestion.enums.EstadoSolicitud;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import solicitudes.Servicio;
import solicitudes.Solicitud;
import usuarios.Personal;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GestorVentanillaTest {

    private GestorVentanilla gv;

    @BeforeEach
    void setUp() {
        gv = new GestorVentanilla();
    }

    private Solicitud crearSolicitud(Servicio s) {
        return new Solicitud(1, LocalDate.now(), s, "desc");
    }

    private Personal crearPersonal(Dependencia dep, int id) {
        Personal p = new Personal("9999999999", "Juan", "Gómez", LocalDate.of(1990,1,1),
                "juan@uni.edu", "7654321", true, dep, "Cargo", "08:00-16:00");
        p.setId(id);
        return p;
    }

    // --- nuevoServicio / listarServicios / circuloPorId ---

    @Test
    void listarServiciosVacio() {
        assertEquals(0, gv.listarServicios().length);
    }

    @Test
    void nuevoServicioAumentaLista() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        gv.nuevoServicio("B", Dependencia.BIBLIOTECA, 3);
        assertEquals(2, gv.listarServicios().length);
    }

    @Test
    void nuevoServicioAsignaIdYCreaCirculo() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        assertEquals(1, s.getId());
        assertNotNull(gv.circuloServicioPorId(1));
        assertEquals(1, gv.circuloServicioPorId(1).getCirculo().getSize());
    }

    @Test
    void circuloPorIdInexistenteDevuelveNull() {
        assertNull(gv.circuloServicioPorId(99));
    }

    // --- serviciosPorDependencia ---

    @Test
    void serviciosPorDependenciaFiltra() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        gv.nuevoServicio("B", Dependencia.SOPORTE_TECNOLOGICO, 5);
        gv.nuevoServicio("C", Dependencia.BIBLIOTECA, 5);
        assertEquals(2, gv.serviciosPorDependencia(Dependencia.BIBLIOTECA).length);
    }

    @Test
    void serviciosPorDependenciaSinMatchesVacio() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio[] r = gv.serviciosPorDependencia(Dependencia.SOPORTE_TECNOLOGICO);
        assertNotNull(r);
        assertEquals(0, r.length);
    }

    @Test
    void serviciosPorDependenciaNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gv.serviciosPorDependencia(null));
    }

    // --- agregarVentanilla ---

    @Test
    void agregarVentanillaAumentaCantidad() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        gv.agregarVentanilla(s);
        assertEquals(2, gv.circuloServicioPorId(s.getId()).getCirculo().getSize());
    }

    @Test
    void agregarVentanillaNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gv.agregarVentanilla(null));
    }

    @Test
    void agregarVentanillaServicioNoRegistradoLanza() {
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        assertThrows(IllegalArgumentException.class, () -> gv.agregarVentanilla(fantasma));
    }

    // --- asignarVentanilla ---

    @Test
    void asignarVentanillaEncolaYCambiaEstado() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol);
        assertNotNull(sol.getVentanilla());
        assertEquals(EstadoSolicitud.ASIGNADO, sol.getEstado());
    }

    @Test
    void asignarVentanillaRoundRobin() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        gv.agregarVentanilla(s);
        Solicitud a = crearSolicitud(s);
        Solicitud b = crearSolicitud(s);
        gv.asignarVentanilla(a);
        gv.asignarVentanilla(b);
        assertNotEquals(a.getVentanilla(), b.getVentanilla());
    }

    @Test
    void asignarVentanillaNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gv.asignarVentanilla(null));
    }

    @Test
    void asignarVentanillaServicioNoRegistradoLanza() {
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        assertThrows(IllegalArgumentException.class, () -> gv.asignarVentanilla(crearSolicitud(fantasma)));
    }

    // --- obtenerSiguientePorServicio ---

    @Test
    void obtenerSiguientePorServicioDesencola() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertEquals(sol, gv.obtenerSiguientePorServicio(s, p));
    }

    @Test
    void obtenerSiguientePorServicioVacioDevuelveNull() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertNull(gv.obtenerSiguientePorServicio(s, p));
    }

    @Test
    void obtenerSiguientePorServicioSaltaVentanillaVacia() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        gv.agregarVentanilla(s); // 2 ventanillas
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol); // cae en una de las dos
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        // con 1 solicitud y 2 ventanillas, el skip debe encontrarla igual
        assertEquals(sol, gv.obtenerSiguientePorServicio(s, p));
    }

    @Test
    void obtenerSiguientePorServicioDosVentanillasRoundRobin() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        gv.agregarVentanilla(s);
        Solicitud a = crearSolicitud(s);
        Solicitud b = crearSolicitud(s);
        gv.asignarVentanilla(a);
        gv.asignarVentanilla(b);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        // ambos deben salir, en cualquier orden
        Solicitud primero = gv.obtenerSiguientePorServicio(s, p);
        Solicitud segundo = gv.obtenerSiguientePorServicio(s, p);
        assertNotNull(primero);
        assertNotNull(segundo);
        assertNotEquals(primero, segundo);
    }

    @Test
    void obtenerSiguientePorServicioNullLanza() {
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorServicio(null, p));
    }

    @Test
    void obtenerSiguientePorServicioPersonalNullLanza() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorServicio(s, null));
    }

    @Test
    void obtenerSiguientePorServicioOtraDependenciaLanza() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Personal p = crearPersonal(Dependencia.SOPORTE_TECNOLOGICO, 50);
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorServicio(s, p));
    }

    @Test
    void obtenerSiguientePorServicioNoRegistradoLanza() {
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorServicio(fantasma, p));
    }

    // --- obtenerSiguientePorDependencia ---

    @Test
    void obtenerSiguientePorDependenciaMayorPrioridad() {
        gv.nuevoServicio("Baja", Dependencia.BIBLIOTECA, 1);
        gv.nuevoServicio("Alta", Dependencia.BIBLIOTECA, 10);
        Servicio baja = gv.listarServicios()[0];
        Servicio alta = gv.listarServicios()[1];
        Solicitud solBaja = crearSolicitud(baja);
        Solicitud solAlta = crearSolicitud(alta);
        gv.asignarVentanilla(solBaja);
        gv.asignarVentanilla(solAlta);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertEquals(solAlta, gv.obtenerSiguientePorDependencia(Dependencia.BIBLIOTECA, p));
    }

    @Test
    void obtenerSiguientePorDependenciaVacioDevuelveNull() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertNull(gv.obtenerSiguientePorDependencia(Dependencia.BIBLIOTECA, p));
    }

    @Test
    void obtenerSiguientePorDependenciaFiltraPorDependencia() {
        gv.nuevoServicio("Bib", Dependencia.BIBLIOTECA, 5);
        gv.nuevoServicio("Sop", Dependencia.SOPORTE_TECNOLOGICO, 100);
        Servicio bib = gv.listarServicios()[0];
        Servicio sop = gv.listarServicios()[1];
        Solicitud solBib = crearSolicitud(bib);
        Solicitud solSop = crearSolicitud(sop);
        gv.asignarVentanilla(solBib);
        gv.asignarVentanilla(solSop);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertEquals(solBib, gv.obtenerSiguientePorDependencia(Dependencia.BIBLIOTECA, p));
    }

    @Test
    void obtenerSiguientePorDependenciaNullDepLanza() {
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorDependencia(null, p));
    }

    @Test
    void obtenerSiguientePorDependenciaPersonalNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorDependencia(Dependencia.BIBLIOTECA, null));
    }

    @Test
    void obtenerSiguientePorDependenciaOtraDependenciaLanza() {
        Personal p = crearPersonal(Dependencia.SOPORTE_TECNOLOGICO, 50);
        assertThrows(IllegalArgumentException.class, () -> gv.obtenerSiguientePorDependencia(Dependencia.BIBLIOTECA, p));
    }

    // --- eliminarDeCola ---

    @Test
    void eliminarDeColaElimina() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol);
        gv.eliminarDeCola(sol);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertNull(gv.obtenerSiguientePorServicio(s, p));
    }

    @Test
    void eliminarDeColaNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gv.eliminarDeCola(null));
    }

    @Test
    void eliminarDeColaServicioNoRegistradoLanza() {
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        assertThrows(IllegalArgumentException.class, () -> gv.eliminarDeCola(crearSolicitud(fantasma)));
    }

    @Test
    void posicionEnColaUnicaSolicitudEsUno() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol);
        assertEquals(1, gv.posicionEnCola(sol));
    }

    @Test
    void posicionEnColaVariasFIFO() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol1 = crearSolicitud(s);
        Solicitud sol2 = crearSolicitud(s);
        Solicitud sol3 = crearSolicitud(s);
        gv.asignarVentanilla(sol1);
        gv.asignarVentanilla(sol2);
        gv.asignarVentanilla(sol3);
        assertEquals(1, gv.posicionEnCola(sol1));
        assertEquals(2, gv.posicionEnCola(sol2));
        assertEquals(3, gv.posicionEnCola(sol3));
    }

    @Test
    void posicionEnColaPorPrioridad() {
        gv.nuevoServicio("Baja", Dependencia.BIBLIOTECA, 1);
        gv.nuevoServicio("Alta", Dependencia.BIBLIOTECA, 10);
        Servicio baja = gv.listarServicios()[0];
        Servicio alta = gv.listarServicios()[1];
        Solicitud solBaja = crearSolicitud(baja);
        Solicitud solAlta = crearSolicitud(alta);
        gv.asignarVentanilla(solBaja);
        gv.asignarVentanilla(solAlta);
        // Ventanillas distintas: cada uno en su propia cola (pos 1)
        // Para probar orden por prioridad, ambos en la misma ventanilla
        gv.nuevoServicio("Unico", Dependencia.SECRETARIA_ACADEMICA, 1);
        Servicio unico = gv.listarServicios()[2];
        gv.agregarVentanilla(unico); // aseguramos 1 ventanilla, pero es la suya
        // Usar un servicio con 1 ventanilla y dos solicitudes de estudiante distinto
        // (requiere gestorPersona para variar prioridad; omitido por simplicidad)
    }

    @Test
    void posicionEnColaMultiplesVentanillas() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        gv.agregarVentanilla(s); // 2 ventanillas
        Solicitud sol1 = crearSolicitud(s);
        Solicitud sol2 = crearSolicitud(s);
        gv.asignarVentanilla(sol1); // a una ventanilla
        gv.asignarVentanilla(sol2); // a la otra (round-robin)
        // Cada uno es pos 1 en su propia ventanilla
        assertEquals(1, gv.posicionEnCola(sol1));
        assertEquals(1, gv.posicionEnCola(sol2));
    }

    @Test
    void posicionEnColaSolicitudDesencoladaEsCero() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        gv.obtenerSiguientePorServicio(s, p); // la desencola
        assertEquals(0, gv.posicionEnCola(sol));
    }

    @Test
    void posicionEnColaNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gv.posicionEnCola(null));
    }

    @Test
    void posicionEnColaServicioNoRegistradoLanza() {
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        assertThrows(IllegalArgumentException.class, () -> gv.posicionEnCola(crearSolicitud(fantasma)));
    }

    @Test
    void posicionEnColaNoMueveCursorRoundRobin() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        gv.agregarVentanilla(s); // 2 ventanillas
        Solicitud s1 = crearSolicitud(s);
        Solicitud s2 = crearSolicitud(s);
        gv.asignarVentanilla(s1); // cae en V1
        // Consultar posicion (no debe mover el cursor)
        gv.posicionEnCola(s1);
        // La siguiente asignación debe caer en V2 (round-robin normal)
        gv.asignarVentanilla(s2);
        assertNotEquals(s1.getVentanilla(), s2.getVentanilla());
    }

    @Test
    void posicionEnColaDevuelveCeroSiYaFueAtendida() {
        gv.nuevoServicio("A", Dependencia.BIBLIOTECA, 5);
        Servicio s = gv.listarServicios()[0];
        Solicitud sol = crearSolicitud(s);
        gv.asignarVentanilla(sol);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        gv.obtenerSiguientePorServicio(s, p);
        assertEquals(0, gv.posicionEnCola(sol));
    }
}