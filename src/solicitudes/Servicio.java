package solicitudes;

import gestion.enums.Dependencia;

public class Servicio {

    private int id;
    private String nombre;
    private Dependencia dependencia;

    public Servicio(String nombre, Dependencia dependencia) {
        this.nombre = nombre;
        this.dependencia = dependencia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Dependencia getDependencia() {
        return dependencia;
    }

    public void setDependencia(Dependencia dependencia) {
        this.dependencia = dependencia;
    }
}
