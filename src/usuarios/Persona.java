package usuarios;

import java.lang.reflect.InaccessibleObjectException;
import java.time.LocalDate;
import java.time.Period;

public abstract class Persona {

    private int id;
    private final String ci;
    private String nombres;
    private String apellidos;
    private final LocalDate fechaNac;
    private String email;
    private String telefono;
    private boolean activo;
    private final TipoUsuario tipo;

    protected Persona(String ci, String nombres, String apellidos, LocalDate fechaNac,
                   String email, String telefono, boolean activo, TipoUsuario tipo) {

        validarCi(ci);
        validarNombres(nombres);
        validarApellidos(apellidos);
        validarFechaNac(fechaNac);
        validarEmail(email);
        validarTelefono(telefono);

        this.id = 0;
        this.ci = ci;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNac = fechaNac;
        this.email = email;
        this.telefono = telefono;
        this.activo = activo;
        this.tipo = tipo;
    }

    private void validarCi(String ci){
        if (ci == null || ci.length()!=10) throw new IllegalArgumentException("Cédula inválida"); //cedula sin 10 digitos
    }
    private void validarNombres(String nombres){
        if (nombres == null || nombres.isBlank()) throw new IllegalArgumentException("Nombre vacío");//nombre vacio
    }
    private void validarApellidos(String apellidos){
        if (apellidos == null || apellidos.isBlank()) throw new IllegalArgumentException("Apellido vacío"); //apellido vacio
    }
    private void validarFechaNac(LocalDate fechaNac){
        if (fechaNac == null) throw new IllegalArgumentException("Fecha de nacimiento vacía");; //sin fecha de nacimiento
        int edad = Period.between(fechaNac,LocalDate.now()).getYears();
        if (edad < 10 || edad > 100) throw new IllegalArgumentException("Menos de 10 o más de 100 años"); //menos de 10 o más de 100 años
    }
    private void validarEmail(String email){
        if (email!= null && !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) throw new IllegalArgumentException("Email no válido"); //algo@algo.algo
    }
    private void validarTelefono(String telefono){
        if (telefono!= null && !telefono.matches("^\\+?\\d{7,17}$")) throw new IllegalArgumentException("Teléfono no válido"); //7-15 dígitos, puede haber + al inicio
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (this.id != 0) throw new IllegalArgumentException("Id no se puede editar");
        if (id <= 0) throw new IllegalArgumentException("Id invalido");
        this.id = id;
    }

    public String getCi() {
        return ci;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        validarNombres(nombres);
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        validarApellidos(apellidos);
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        validarTelefono(telefono);
        this.telefono = telefono;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public TipoUsuario getTipo(){
        return this.tipo;
    }

    @Override
    public String toString() {
        return "Usuarios.Persona{id=" + id + ", ci='" + ci + "', nombres='" + nombres +
                "', apellidos='" + apellidos + "', email='" + email +
                "', telefono='" + telefono + "', activo=" + activo + "}";
    }
}
