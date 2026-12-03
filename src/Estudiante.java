import java.time.LocalDate;

public class Estudiante extends Persona {

    private String carrera;
    private int semestre;

    public Estudiante(String ci, String nombres, String apellidos, LocalDate fechaNac,
                      String email, String telefono, boolean activo,
                      String carrera, int semestre) {
        super(ci, nombres, apellidos, fechaNac, email, telefono, activo);
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    @Override
    public int getId() {
        return super.getId();
    }

    @Override
    public void setId(int id) {
        super.setId(id);
    }

    @Override
    public String getCi() {
        return super.getCi();
    }

    @Override
    public void setCi(String ci) {
        super.setCi(ci);
    }

    @Override
    public String getNombres() {
        return super.getNombres();
    }

    @Override
    public void setNombres(String nombres) {
        super.setNombres(nombres);
    }

    @Override
    public String getApellidos() {
        return super.getApellidos();
    }

    @Override
    public void setApellidos(String apellidos) {
        super.setApellidos(apellidos);
    }

    @Override
    public LocalDate getFechaNac() {
        return super.getFechaNac();
    }

    @Override
    public void setFechaNac(LocalDate fechaNac) {
        super.setFechaNac(fechaNac);
    }

    @Override
    public String getEmail() {
        return super.getEmail();
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
    }

    @Override
    public String getTelefono() {
        return super.getTelefono();
    }

    @Override
    public void setTelefono(String telefono) {
        super.setTelefono(telefono);
    }

    @Override
    public boolean isActivo() {
        return super.isActivo();
    }

    @Override
    public void setActivo(boolean activo) {
        super.setActivo(activo);
    }

    @Override
    public String toString() {
        return "Estudiante{" + super.toString() +
                ", carrera='" + carrera + "', semestre=" + semestre + "}";
    }
}
