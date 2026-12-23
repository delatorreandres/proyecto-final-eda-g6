package gestion;

import estructuras.ArregloDinamico;
import estructuras.TablaHash;
import usuarios.Persona;
import usuarios.SesionUsuario;
import usuarios.TipoUsuario;
import usuarios.Usuario;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;

public class GestorUsuario {

    private ArregloDinamico<Usuario> arregloUsuarios;
    private TablaHash<String, Usuario> hashUsuario;

    public GestorUsuario() {
        this.arregloUsuarios = new ArregloDinamico<>();
        this.hashUsuario = new TablaHash<>();
    }

    private int validar(String usuario, String password, TipoUsuario tipo, String ciPersona, GestorPersona gestorPersona){
        if (usuario == null || usuario.isBlank()) throw new IllegalArgumentException("El usuario no puede estar vacío");
        if (hashUsuario.buscar(usuario) != null) throw new IllegalArgumentException("Usuario existente");
        if (password == null || password.isBlank()) throw new IllegalArgumentException("La contraseña no puede estar vacía");
        if (tipo == null) throw new IllegalArgumentException("El tipo de usuario no puede estar vacío");
        if (ciPersona == null || ciPersona.isBlank()) throw new IllegalArgumentException("El usuario debe tener cédula");
        if (gestorPersona == null) throw new IllegalArgumentException("El gestor de personas no debe ser null");
        Persona p = gestorPersona.buscarHashPorCi(ciPersona);
        if (p == null) throw new IllegalArgumentException("El usuario debe hacer referencia a una persona registrada");
        return p.getId();
    }

    private byte[] sha256 (byte[] salt, String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        md.update(password.getBytes(StandardCharsets.UTF_8));
        return md.digest();
    }

    public void crearUsuario (String usuario, String password, TipoUsuario tipo, String ciPersona, GestorPersona gestorPersona) throws IllegalStateException {
        int id = validar(usuario, password, tipo, ciPersona, gestorPersona);
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        byte[] passwordHash;
        try {
            passwordHash = sha256(salt, password);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Error inesperado");
        }
        Usuario nuevo = new Usuario(usuario, salt, passwordHash, tipo, true, id);
        arregloUsuarios.insertar(nuevo);
        hashUsuario.insertar(usuario, nuevo);
    }

    public void cambiarPassword (String usuario, String nuevoPassword){
        if (usuario == null || usuario.isBlank()) throw new IllegalArgumentException("El usuario no puede estar vacío");
        Usuario u = hashUsuario.buscar(usuario);
        if (u == null) throw new IllegalArgumentException("Usuario inexistente");
        if (nuevoPassword == null || nuevoPassword.isBlank()) throw new IllegalArgumentException("La contraseña no puede estar vacía");

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        byte[] passwordHash;
        try {
            passwordHash = sha256(salt, nuevoPassword);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Error inesperado");
        }

        u.nuevoPassword(salt,passwordHash);
    }

    //TODO eliminar hash
    /*
    public void cambiarNombreUsuario (String usuario, String nuevoUsuario){
        if (usuario == null || usuario.isBlank()) throw new IllegalArgumentException("El usuario no puede estar vacío");
        if (nuevoUsuario == null || nuevoUsuario.isBlank()) throw new IllegalArgumentException("El usuario no puede estar vacío");
        Usuario viejo = hashUsuario.buscar(usuario);
        if (viejo == null) throw new IllegalArgumentException("Usuario inexistente");
        if (hashUsuario.buscar(nuevoUsuario) != null) throw new IllegalArgumentException("Usuario existente");

        viejo.setActivo(false);

        Usuario nuevo = new Usuario(nuevoUsuario,viejo.getSalt(), viejo.getPasswordHash(), viejo.getRol(), true, viejo.getIdPersona());

        hashUsuario.insertar(nuevoUsuario,nuevo);
        arregloUsuarios.insertar(nuevo);
    }*/

    public void desactivarUsuario (String usuario) {
        if (usuario == null)  throw new IllegalArgumentException("No se proporciona el usuario");
        Usuario u = hashUsuario.buscar(usuario);
        if (u == null) throw new IllegalArgumentException("Usuario inexistente");
        if (u.isActivo()) u.setActivo(false);
    }

    public void activarUsuario (String usuario) {
        if (usuario == null)  throw new IllegalArgumentException("No se proporciona el usuario");
        Usuario u = hashUsuario.buscar(usuario);
        if (u == null) throw new IllegalArgumentException("Usuario inexistente");
        if (!u.isActivo()) u.setActivo(true);
    }

    public boolean existeUsuario (String usuario){
        return hashUsuario.buscar(usuario) != null;
    }

    public SesionUsuario loginUsuario (String usuario, String password) {
        if (usuario == null) throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        if (!existeUsuario(usuario)) throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        Usuario u = hashUsuario.buscar(usuario);
        if (!u.isActivo())  throw new IllegalArgumentException("Usuario o contraseña incorrectos");

        byte[] intento;
        try {
            intento = sha256(u.getSalt(),password);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Error inesperado");
        }
        if (!Arrays.equals(u.getPasswordHash(), intento)) throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        return new SesionUsuario(usuario, u.getRol(), u.getIdPersona());
    }
}
