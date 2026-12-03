import java.time.LocalDate;

public class Persona {

    private int id;
    private String ci;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNac;
    private String email;
    private String telefono;
    private boolean activo;

    public Persona(String ci, String nombres, String apellidos, LocalDate fechaNac,
                   String email, String telefono, boolean activo) {
        this.ci = ci;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNac = fechaNac;
        this.email = email;
        this.telefono = telefono;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Persona{id=" + id + ", ci='" + ci + "', nombres='" + nombres +
                "', apellidos='" + apellidos + "', email='" + email +
                "', telefono='" + telefono + "', activo=" + activo + "}";
    }
}
