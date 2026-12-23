package usuarios;

public class SesionUsuario {

    private final String username;
    private final TipoUsuario rol;
    private final int idPersona;

    public SesionUsuario(String username, TipoUsuario rol, int idPersona) {
        this.username = username;
        this.rol = rol;
        this.idPersona = idPersona;
    }

    public String getUsername() {
        return username;
    }

    public TipoUsuario getRol() {
        return rol;
    }

    public int getIdPersona() {
        return idPersona;
    }
}
