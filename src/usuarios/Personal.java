package usuarios;

import gestion.enums.Dependencia;

import java.time.LocalDate;

public class Personal extends Persona {

    private Dependencia area;
    private String cargo;
    private String horario;

    public Personal(String ci, String nombres, String apellidos, LocalDate fechaNac,
                    String email, String telefono, boolean activo,
                    Dependencia area, String cargo, String horario) {
        super(ci, nombres, apellidos, fechaNac, email, telefono, activo, TipoUsuario.PERSONAL);
        validarCargo(cargo);
        validarArea(area);
        this.area = area;
        this.cargo = cargo;
        this.horario = horario;
    }

    private void validarCargo (String cargo){
        if (cargo == null || cargo.isBlank()) throw new IllegalArgumentException("Cargo vacío"); //cargo vacío
    }
    private void validarArea(Dependencia area){
        if (area == null) throw new IllegalArgumentException("Área vacía"); //area vacía
    }

    public Dependencia getArea() {
        return area;
    }

    public void setArea(Dependencia area) {
        this.area = area;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        validarCargo(cargo);
        this.cargo = cargo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    @Override
    public String toString() {
        return "Usuarios.Personal{" + super.toString() +
                ", area='" + area + "', cargo='" + cargo + "', horario='" + horario + "}";
    }
}
