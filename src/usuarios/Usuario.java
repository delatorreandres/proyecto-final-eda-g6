package usuarios;

public class Usuario {

    final private String usuario;
    private byte[] salt;
    private byte[] passwordHash;
    private TipoUsuario rol;
    private boolean activo;
    private int idPersona;

    public Usuario(String usuario, byte[] salt, byte[] passwordHash, TipoUsuario rol, boolean activo, int idPersona) {
        this.usuario = usuario;
        this.salt = salt;
        this.passwordHash = passwordHash;
        this.rol = rol;
        this.activo = activo;
        this.idPersona = idPersona;
    }

    public void nuevoPassword(byte[] salt, byte[] passwordHash){
        this.salt = salt;
        this.passwordHash = passwordHash;
    }

    public String getUsuario() {
        return usuario;
    }

    public byte[] getSalt() {
        return salt;
    }

    public byte[] getPasswordHash() {
        return passwordHash;
    }

    public TipoUsuario getRol() {
        return rol;
    }

    public void setRol(TipoUsuario rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }
}
