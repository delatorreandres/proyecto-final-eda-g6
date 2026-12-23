package usuarios;

import java.time.LocalDate;
import java.time.Period;

public class Estudiante extends Persona {

    private String carrera;
    private int semestre;
    private int prioridadBase;

    public Estudiante(String ci, String nombres, String apellidos, LocalDate fechaNac,
                      String email, String telefono, boolean activo,
                      String carrera, int semestre, boolean discapacidad, boolean beca) {
        super(ci, nombres, apellidos, fechaNac, email, telefono, activo, TipoUsuario.ESTUDIANTE);
        validarCarrera(carrera);
        validarSemestre(semestre);
        this.carrera = carrera;
        this.semestre = semestre;
        setPrioridad(discapacidad, beca);
    }

    public int getPrioridadBase() {
        return prioridadBase;
    }

    private void setPrioridad(boolean discapacidad, boolean beca) {
        if (discapacidad) this.prioridadBase += 10;
        if (beca) this.prioridadBase += 5;
    }

    private void validarCarrera(String carrera){
        if (carrera == null || carrera.isBlank()) throw new IllegalArgumentException("Carrera vacía"); //carrera vacía
    }

    private void validarSemestre(int semestre){
        if (semestre < 1 || semestre >= 20) throw new IllegalArgumentException("Semestre inválido"); //semestre no entre 0 y 20
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        validarCarrera(carrera);
        this.carrera = carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        validarSemestre(semestre);
        this.semestre = semestre;
    }

    @Override
    public String toString() {
        return "Usuarios.Estudiante{" + super.toString() +
                ", carrera='" + carrera + "', semestre=" + semestre + "}";
    }
}
