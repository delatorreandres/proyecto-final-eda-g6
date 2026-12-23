package test;

import gestion.GestorPersona;
import gestion.GestorSolicitud;
import gestion.GestorVentanilla;
import gestion.enums.Dependencia;
import gestion.enums.EstadoSolicitud;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import solicitudes.Servicio;
import solicitudes.Solicitud;
import usuarios.Estudiante;
import usuarios.Personal;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GestorSolicitudTest {

    private GestorVentanilla gv;
    private GestorPersona gp;
    private GestorSolicitud gs;
    private Servicio servicio;

    @BeforeEach
    void setUp() {
        gv = new GestorVentanilla();
        gp = new GestorPersona();
        gs = new GestorSolicitud(gv, gp);
        gv.nuevoServicio("Préstamo", Dependencia.BIBLIOTECA, 5);
        servicio = gv.listarServicios()[0];
        gp.registrar(new Estudiante("1234567890", "Ana", "Pérez", LocalDate.of(2000,1,1),
                "ana@uni.edu", "1234567", true, "Sistemas", 5, false, false)); // id 1
    }

    private Personal crearPersonal(Dependencia dep, int id) {
        Personal p = new Personal("9999999999", "Juan", "Gómez", LocalDate.of(1990,1,1),
                "juan@uni.edu", "7654321", true, dep, "Cargo", "08:00-16:00");
        p.setId(id);
        return p;
    }

    // --- registrar ---

    @Test
    void registrarAsignaIdEstadoYVentanilla() {
        Solicitud s = gs.registrar(1, servicio, "desc");
        assertEquals(1, s.getIdSolicitud());
        assertEquals(EstadoSolicitud.ASIGNADO, s.getEstado());
        assertNotNull(s.getVentanilla());
    }

    @Test
    void registrarIdsSecuenciales() {
        Solicitud s1 = gs.registrar(1, servicio, "d1");
        Solicitud s2 = gs.registrar(1, servicio, "d2");
        assertEquals(1, s1.getIdSolicitud());
        assertEquals(2, s2.getIdSolicitud());
    }

    @Test
    void registrarPrioridadBase() {
        Solicitud s = gs.registrar(1, servicio, "d");
        assertEquals(5, s.getPrioridad()); // servicio 5 + est 0
    }

    @Test
    void registrarPrioridadConBeca() {
        gp.registrar(new Estudiante("1111111111", "B", "C", LocalDate.of(2000,1,1),
                "b@uni.edu", "1111111", true, "Sistemas", 5, false, true)); // id 2
        Solicitud s = gs.registrar(2, servicio, "d");
        assertEquals(10, s.getPrioridad()); // 5 + beca 5
    }

    @Test
    void registrarPrioridadConDiscapacidad() {
        gp.registrar(new Estudiante("2222222222", "D", "E", LocalDate.of(2000,1,1),
                "d@uni.edu", "2222222", true, "Sistemas", 5, true, false)); // id 2
        Solicitud s = gs.registrar(2, servicio, "d");
        assertEquals(15, s.getPrioridad()); // 5 + 10
    }

    @Test
    void registrarIdInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gs.registrar(999, servicio, "d"));
    }

    @Test
    void registrarPersonaNoEstudianteLanza() {
        gp.registrar(new Personal("9999999999", "Juan", "Gómez", LocalDate.of(1990,1,1),
                "juan@uni.edu", "7654321", true, Dependencia.BIBLIOTECA, "Cargo", "08:00-16:00")); // id 2
        assertThrows(IllegalArgumentException.class, () -> gs.registrar(2, servicio, "d"));
    }

    @Test
    void registrarServicioNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gs.registrar(1, null, "d"));
    }

    @Test
    void registrarServicioNoRegistradoLanza() {
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        assertThrows(IllegalArgumentException.class, () -> gs.registrar(1, fantasma, "d"));
    }

    // --- buscar / modificar ---

    @Test
    void buscarHashPorIdExistente() {
        Solicitud s = gs.registrar(1, servicio, "d");
        assertEquals(s, gs.buscarHashPorId(s.getIdSolicitud()));
    }

    @Test
    void buscarHashPorIdInexistenteDevuelveNull() {
        assertNull(gs.buscarHashPorId(99));
    }

    @Test
    void modificarDescripcion() {
        Solicitud s = gs.registrar(1, servicio, "orig");
        gs.modificarDescripcion(s.getIdSolicitud(), "nueva");
        assertEquals("nueva", s.getDescripcion());
    }

    @Test
    void modificarDescripcionInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gs.modificarDescripcion(99, "x"));
    }

    // --- atender ---

    @Test
    void atenderSeteaEstadoIdYFecha() {
        Solicitud s = gs.registrar(1, servicio, "d");
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        gs.atender(s, p);
        assertEquals(EstadoSolicitud.ATENDIENDO, s.getEstado());
        assertEquals(50, s.getIdPersonalAtiende());
        assertNotNull(s.getFechaAtencion());
    }

    @Test
    void atenderEstadoNoAsignadoLanza() {
        Solicitud s = gs.registrar(1, servicio, "d");
        s.setEstado(EstadoSolicitud.ATENDIDO);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertThrows(IllegalArgumentException.class, () -> gs.atender(s, p));
    }

    @Test
    void atenderNullSolicitudLanza() {
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertThrows(IllegalArgumentException.class, () -> gs.atender(null, p));
    }

    @Test
    void atenderNullPersonalLanza() {
        Solicitud s = gs.registrar(1, servicio, "d");
        assertThrows(IllegalArgumentException.class, () -> gs.atender(s, null));
    }

    @Test
    void atenderPersonalOtraDependenciaLanza() {
        Solicitud s = gs.registrar(1, servicio, "d");
        Personal p = crearPersonal(Dependencia.SOPORTE_TECNOLOGICO, 50);
        assertThrows(IllegalArgumentException.class, () -> gs.atender(s, p));
    }

    // --- atenderSiguiente ---

    @Test
    void atenderSiguientePorDependenciaDesencolaYAtiende() {
        Solicitud s = gs.registrar(1, servicio, "d");
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertEquals(s, gs.atenderSiguiente(Dependencia.BIBLIOTECA, p));
        assertEquals(EstadoSolicitud.ATENDIENDO, s.getEstado());
    }

    @Test
    void atenderSiguientePorDependenciaVaciaDevuelveNull() {
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertNull(gs.atenderSiguiente(Dependencia.BIBLIOTECA, p));
    }

    @Test
    void atenderSiguientePorServicioDesencolaYAtiende() {
        Solicitud s = gs.registrar(1, servicio, "d");
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertEquals(s, gs.atenderSiguiente(servicio, p));
        assertEquals(EstadoSolicitud.ATENDIENDO, s.getEstado());
    }

    @Test
    void atenderSiguientePorServicioEspecificoNoTocaOtro() {
        gv.nuevoServicio("Otro", Dependencia.BIBLIOTECA, 5);
        Servicio otro = gv.listarServicios()[1];
        Solicitud solServ = gs.registrar(1, servicio, "d1");
        Solicitud solOtro = gs.registrar(1, otro, "d2");
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertEquals(solServ, gs.atenderSiguiente(servicio, p));
        assertEquals(solOtro, gs.atenderSiguiente(otro, p));
    }

    // --- resolver ---

    @Test
    void resolverEnAtendiendoCambiaAAtendido() {
        Solicitud s = gs.registrar(1, servicio, "d");
        s.setEstado(EstadoSolicitud.ATENDIENDO);
        gs.resolverAtencion(s);
        assertEquals(EstadoSolicitud.ATENDIDO, s.getEstado());
    }

    @Test
    void resolverEnAsignadoNoCambia() {
        Solicitud s = gs.registrar(1, servicio, "d");
        gs.resolverAtencion(s);
        assertEquals(EstadoSolicitud.ASIGNADO, s.getEstado());
    }

    @Test
    void resolverNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gs.resolverAtencion(null));
    }

    // --- derivar ---

    @Test
    void derivarMarcaOriginalYRegistraNueva() {
        gv.nuevoServicio("Otro", Dependencia.SOPORTE_TECNOLOGICO, 3);
        Servicio otro = gv.listarServicios()[1];
        Solicitud orig = gs.registrar(1, servicio, "d");
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        gs.atenderSiguiente(Dependencia.BIBLIOTECA, p); // deja orig ATENDIENDO
        Solicitud nueva = gs.derivarSolicitud(orig, otro);
        assertEquals(EstadoSolicitud.DERIVADO, orig.getEstado());
        assertNotSame(orig, nueva);
        assertEquals(2, nueva.getIdSolicitud());
        assertEquals(EstadoSolicitud.ASIGNADO, nueva.getEstado());
        assertEquals(otro, nueva.getServicio());
        assertEquals(3, nueva.getPrioridad()); // servicio 3 + est 0
    }

    @Test
    void derivarNoAtendiendoLanza() {
        gv.nuevoServicio("Otro", Dependencia.SOPORTE_TECNOLOGICO, 3);
        Servicio otro = gv.listarServicios()[1];
        Solicitud orig = gs.registrar(1, servicio, "d"); // ASIGNADO
        assertThrows(IllegalArgumentException.class, () -> gs.derivarSolicitud(orig, otro));
    }

    @Test
    void derivarServicioNoRegistradoLanza() {
        Solicitud orig = gs.registrar(1, servicio, "d");
        orig.setEstado(EstadoSolicitud.ATENDIENDO);
        Servicio fantasma = new Servicio("X", Dependencia.BIBLIOTECA, 5);
        fantasma.setId(999);
        assertThrows(IllegalArgumentException.class, () -> gs.derivarSolicitud(orig, fantasma));
    }

    @Test
    void derivarNullSolicitudLanza() {
        assertThrows(IllegalArgumentException.class, () -> gs.derivarSolicitud(null, servicio));
    }

    @Test
    void derivarNullServicioLanza() {
        Solicitud orig = gs.registrar(1, servicio, "d");
        orig.setEstado(EstadoSolicitud.ATENDIENDO);
        assertThrows(IllegalArgumentException.class, () -> gs.derivarSolicitud(orig, null));
    }

    // --- cancelar ---

    @Test
    void cancelarEnAsignadoCambiaACancelado() {
        Solicitud s = gs.registrar(1, servicio, "d");
        gs.cancelarSolicitud(s);
        assertEquals(EstadoSolicitud.CANCELADO, s.getEstado());
    }

    @Test
    void cancelarEnAtendiendoCambiaACancelado() {
        Solicitud s = gs.registrar(1, servicio, "d");
        s.setEstado(EstadoSolicitud.ATENDIENDO);
        gs.cancelarSolicitud(s);
        assertEquals(EstadoSolicitud.CANCELADO, s.getEstado());
    }

    @Test
    void cancelarEnAtendidoNoCambia() {
        Solicitud s = gs.registrar(1, servicio, "d");
        s.setEstado(EstadoSolicitud.ATENDIDO);
        gs.cancelarSolicitud(s);
        assertEquals(EstadoSolicitud.ATENDIDO, s.getEstado());
    }

    @Test
    void cancelarEnDerivadoNoCambia() {
        Solicitud s = gs.registrar(1, servicio, "d");
        s.setEstado(EstadoSolicitud.DERIVADO);
        gs.cancelarSolicitud(s);
        assertEquals(EstadoSolicitud.DERIVADO, s.getEstado());
    }

    @Test
    void cancelarNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gs.cancelarSolicitud(null));
    }

    @Test
    void cancelarDesencola() {
        Solicitud s = gs.registrar(1, servicio, "d");
        gs.cancelarSolicitud(s);
        Personal p = crearPersonal(Dependencia.BIBLIOTECA, 50);
        assertNull(gs.atenderSiguiente(Dependencia.BIBLIOTECA, p));
    }
}