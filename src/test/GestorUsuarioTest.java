package test;

import gestion.GestorPersona;
import gestion.GestorUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import usuarios.Estudiante;
import usuarios.SesionUsuario;
import usuarios.TipoUsuario;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GestorUsuarioTest {

    private GestorPersona gp;
    private GestorUsuario gu;
    private final String CI = "1234567890";
    private final String USER = "ana";
    private final String PASS = "secreta";
    private final TipoUsuario ROL = TipoUsuario.ESTUDIANTE;

    @BeforeEach
    void setUp() {
        gp = new GestorPersona();
        gu = new GestorUsuario();
        gp.registrar(new Estudiante(CI, "Ana", "Pérez", LocalDate.of(2000,1,1),
                "ana@uni.edu", "1234567", true, "Sistemas", 5, false, false));
    }

    // --- crearUsuario ---

    @Test
    void crearUsuarioExitoso() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertTrue(gu.existeUsuario(USER));
    }

    @Test
    void crearUsuarioUsernameVacioONullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario("", PASS, ROL, CI, gp));
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario("  ", PASS, ROL, CI, gp));
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(null, PASS, ROL, CI, gp));
    }

    @Test
    void crearUsuarioDuplicadoLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, "otra", ROL, CI, gp));
    }

    @Test
    void crearUsuarioPasswordVacioONullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, "", ROL, CI, gp));
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, "  ", ROL, CI, gp));
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, null, ROL, CI, gp));
    }

    @Test
    void crearUsuarioTipoNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, PASS, null, CI, gp));
    }

    @Test
    void crearUsuarioCiVaciaONullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, PASS, ROL, "", gp));
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, PASS, ROL, null, gp));
    }

    @Test
    void crearUsuarioGestorPersonaNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, PASS, ROL, CI, null));
    }

    @Test
    void crearUsuarioPersonaInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.crearUsuario(USER, PASS, ROL, "0000000000", gp));
    }

    // --- existeUsuario ---

    @Test
    void existeUsuarioInexistenteEsFalse() {
        assertFalse(gu.existeUsuario(USER));
        assertFalse(gu.existeUsuario("otro"));
    }

    @Test
    void existeUsuarioExistenteEsTrue() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertTrue(gu.existeUsuario(USER));
    }

    // --- loginUsuario ---

    @Test
    void loginExitosoDevuelveSesion() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        SesionUsuario sesion = gu.loginUsuario(USER, PASS);
        assertEquals(USER, sesion.getUsername());
        assertEquals(ROL, sesion.getRol());
        assertEquals(1, sesion.getIdPersona());
    }

    @Test
    void loginPasswordIncorrectoLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(USER, "otra"));
    }

    @Test
    void loginUsuarioInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(USER, PASS));
    }

    @Test
    void loginUsuarioNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(null, PASS));
    }

    @Test
    void loginPasswordNullLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertThrows(RuntimeException.class, () -> gu.loginUsuario(USER, null));
    }

    // --- cambiarPassword ---

    @Test
    void cambiarPasswordLoginViejoFallaYNuevoFunciona() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        gu.cambiarPassword(USER, "nueva");
        assertNotNull(gu.loginUsuario(USER, "nueva"));
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(USER, PASS));
    }

    @Test
    void cambiarPasswordUsuarioInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.cambiarPassword(USER, "nueva"));
    }

    @Test
    void cambiarPasswordNuevaVaciaONullLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertThrows(IllegalArgumentException.class, () -> gu.cambiarPassword(USER, ""));
        assertThrows(IllegalArgumentException.class, () -> gu.cambiarPassword(USER, null));
    }

    @Test
    void cambiarPasswordUsuarioVacioONullLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        assertThrows(IllegalArgumentException.class, () -> gu.cambiarPassword("", "nueva"));
        assertThrows(IllegalArgumentException.class, () -> gu.cambiarPassword(null, "nueva"));
    }

    @Test
    void cambiarPasswordDosVecesAmbasInvalidanAnterior() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        gu.cambiarPassword(USER, "pass1");
        gu.cambiarPassword(USER, "pass2");
        assertNotNull(gu.loginUsuario(USER, "pass2"));
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(USER, "pass1"));
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(USER, PASS));
    }

    // --- activar / desactivar ---

    @Test
    void loginUsuarioDesactivadoLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        gu.desactivarUsuario(USER);
        assertThrows(IllegalArgumentException.class, () -> gu.loginUsuario(USER, PASS));
    }

    @Test
    void reactivarUsuarioPermiteLogin() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        gu.desactivarUsuario(USER);
        gu.activarUsuario(USER);
        assertNotNull(gu.loginUsuario(USER, PASS));
    }

    @Test
    void desactivarUsuarioInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.desactivarUsuario(USER));
    }

    @Test
    void activarUsuarioInexistenteLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.activarUsuario(USER));
    }

    @Test
    void desactivarUsuarioNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.desactivarUsuario(null));
    }

    @Test
    void activarUsuarioNullLanza() {
        assertThrows(IllegalArgumentException.class, () -> gu.activarUsuario(null));
    }

    @Test
    void desactivarDosVecesNoLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        gu.desactivarUsuario(USER);
        assertDoesNotThrow(() -> gu.desactivarUsuario(USER));
    }

    @Test
    void activarDosVecesNoLanza() {
        gu.crearUsuario(USER, PASS, ROL, CI, gp);
        gu.activarUsuario(USER);
        assertDoesNotThrow(() -> gu.activarUsuario(USER));
    }
}