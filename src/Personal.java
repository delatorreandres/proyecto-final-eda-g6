import java.time.LocalDate;

public class Personal extends Persona {

    private String area;
    private String cargo;
    private String horario;

    public Personal(String ci, String nombres, String apellidos, LocalDate fechaNac,
                    String email, String telefono, boolean activo,
                    String area, String cargo, String horario) {
        super(ci, nombres, apellidos, fechaNac, email, telefono, activo);
        this.area = area;
        this.cargo = cargo;
        this.horario = horario;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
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
        return "Personal{" + super.toString() +
                ", area='" + area + "', cargo='" + cargo + "', horario='" + horario + "}";
    }
}
