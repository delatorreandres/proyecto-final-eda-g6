package test;

import gestion.GestorPersona;
import gestion.enums.Dependencia;
import org.junit.jupiter.api.Test;
import usuarios.Estudiante;
import usuarios.Persona;
import usuarios.Personal;
import usuarios.TipoUsuario;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GestorPersonaTest {

    private Estudiante crearEstudianteValido(String ci) {
        return new Estudiante(ci, "Ana", "Pérez", LocalDate.of(2000,1,1),
                "ana@uni.edu", "1234567", true,
                "Sistemas", 5, false, false);
    }

    private Personal crearPersonalValido(String ci) {
        return new Personal(ci, "Juan", "Gómez", LocalDate.of(2000,1,1),
                "juan@uni.edu", "1234567", true,
                Dependencia.BIBLIOTECA, "Bibliotecario","10-18");
    }

    private boolean contieneActivoPersonas(Persona[] activos, Persona p){
        for (int i = 0; i < activos.length; i++) {
            if (activos[i].equals(p)) return true;
        }
        return false;
    }

    @Test
    void registrarBuscarIdUno(){
        String cedula = "1234567890";
        Estudiante est = crearEstudianteValido(cedula);
        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est);
        assertEquals(1,gestor.buscarHashPorId(1).getId());
        assertEquals(est,gestor.buscarHashPorId(1));
    }

    @Test
    void registrarBuscarCiUno(){
        String cedula = "1234567890";
        Estudiante est = crearEstudianteValido(cedula);
        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est);
        assertEquals(cedula,gestor.buscarHashPorCi(cedula).getCi());
        assertEquals(est,gestor.buscarHashPorCi(cedula));
    }

    @Test
    void secuenciaId(){
        Estudiante est1 = crearEstudianteValido("1234567890");
        Estudiante est2 = crearEstudianteValido("1234567891");
        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est1);
        assertEquals(1,gestor.buscarHashPorId(1).getId());
        gestor.registrar(est2);
        assertEquals(2,gestor.buscarHashPorId(2).getId());
    }

    @Test
    void cedulaDuplicada(){
        Estudiante est1 = crearEstudianteValido("1234567890");
        Estudiante est2 = crearEstudianteValido("1234567890");
        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est1);
        assertThrows(IllegalArgumentException.class, ()->gestor.registrar(est2));
        assertEquals(est1,gestor.buscarHashPorCi("1234567890"));
        assertEquals(1,gestor.listarTodo().length);
    }

    @Test
    void buscarIdInexistente(){
        GestorPersona gestor = new GestorPersona();
        assertNull(gestor.buscarHashPorId(1));
    }

    @Test
    void buscarCiInexistente(){
        GestorPersona gestor = new GestorPersona();
        assertNull(gestor.buscarHashPorCi("1234567890"));
    }

    @Test
    void listarVarios(){
        String cedula1 = "1234567890";
        String cedula2 = "1234567891";
        String cedula3 = "1234567892";

        Estudiante est1 = crearEstudianteValido(cedula1);
        Estudiante est2 = crearEstudianteValido(cedula2);
        Estudiante est3 = crearEstudianteValido(cedula3);

        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est1);
        gestor.registrar(est2);
        gestor.registrar(est3);

        assertEquals(3,gestor.listarTodo().length);
        assertEquals(est1,gestor.listarTodo()[0]);
        assertEquals(est2,gestor.listarTodo()[1]);
        assertEquals(est3,gestor.listarTodo()[2]);
    }

    @Test
    void listarVacio(){
        GestorPersona gestor = new GestorPersona();
        assertEquals(0,gestor.listarTodo().length);
    }

    @Test
    void listarVariosActivos(){
        String cedula1 = "1234567890";
        String cedula2 = "1234567891";
        String cedula3 = "1234567892";

        Estudiante est1 = crearEstudianteValido(cedula1);
        Estudiante est2 = crearEstudianteValido(cedula2);
        Estudiante est3 = crearEstudianteValido(cedula3);

        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est1);
        gestor.registrar(est2);
        gestor.registrar(est3);

        gestor.buscarHashPorId(2).setActivo(false);

        Persona[] activos = gestor.listarActivos();
        assertEquals(2,activos.length);

        assertTrue(contieneActivoPersonas(activos,est1));
        assertFalse(contieneActivoPersonas(activos,est2));
        assertTrue(contieneActivoPersonas(activos,est3));

        for (Persona p : activos) assertNotNull(p);
    }

    @Test
    void listarTodosInactivos(){
        String cedula1 = "1234567890";
        String cedula2 = "1234567891";
        String cedula3 = "1234567892";

        Estudiante est1 = crearEstudianteValido(cedula1);
        Estudiante est2 = crearEstudianteValido(cedula2);
        Estudiante est3 = crearEstudianteValido(cedula3);

        GestorPersona gestor = new GestorPersona();
        gestor.registrar(est1);
        gestor.registrar(est2);
        gestor.registrar(est3);

        gestor.buscarHashPorId(1).setActivo(false);
        gestor.buscarHashPorId(2).setActivo(false);
        gestor.buscarHashPorId(3).setActivo(false);

        assertEquals(0,gestor.listarActivos().length);
        assertEquals(est1,gestor.listarTodo()[0]);
        assertEquals(est2,gestor.listarTodo()[1]);
        assertEquals(est3,gestor.listarTodo()[2]);
    }

    @Test
    void registroBusquedaEstPersonal (){
        String cedula1 = "1234567890";
        String cedula2 = "1234567891";
        String cedula3 = "1234567892";
        String cedula4 = "1234567893";
        String cedula5 = "1234567894";

        Estudiante est1 = crearEstudianteValido(cedula1);
        Estudiante est2 = crearEstudianteValido(cedula2);
        Estudiante est3 = crearEstudianteValido(cedula3);

        Personal per1 = crearPersonalValido(cedula4);
        Personal per2 = crearPersonalValido(cedula5);

        GestorPersona gestor = new GestorPersona();

        gestor.registrar(est1);
        gestor.registrar(per1);
        gestor.registrar(est2);
        gestor.registrar(per2);
        gestor.registrar(est3);

        assertEquals(est1,gestor.buscarHashPorId(1));
        assertEquals(per1,gestor.buscarHashPorId(2));
        assertEquals(est2,gestor.buscarHashPorId(3));
        assertEquals(per2,gestor.buscarHashPorId(4));
        assertEquals(est3,gestor.buscarHashPorId(5));

        assertEquals(est1,gestor.buscarHashPorCi(cedula1));
        assertEquals(est2,gestor.buscarHashPorCi(cedula2));
        assertEquals(est3,gestor.buscarHashPorCi(cedula3));
        assertEquals(per1,gestor.buscarHashPorCi(cedula4));
        assertEquals(per2,gestor.buscarHashPorCi(cedula5));
    }

    @Test
    void validarTipo(){
        GestorPersona gestor = new GestorPersona();
        gestor.registrar(crearEstudianteValido("1234567890"));
        gestor.registrar(crearPersonalValido("1234567891"));
        assertEquals(TipoUsuario.ESTUDIANTE, gestor.buscarHashPorCi("1234567890").getTipo());
        assertEquals(TipoUsuario.PERSONAL, gestor.buscarHashPorCi("1234567891").getTipo());
    }

    /*@Test
    void sobreescribirPersonalEstudiante(){
        GestorPersona gestor = new GestorPersona();
        gestor.registrar(crearEstudianteValido("1234567890"));
        assertEquals(1,gestor.listarTodo().length);
        gestor.registrar(crearPersonalValido("1234567890"));
        assertEquals(1,gestor.listarTodo().length);
    }*/
}