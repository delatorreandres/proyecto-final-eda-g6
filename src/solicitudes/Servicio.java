package solicitudes;

import gestion.enums.Dependencia;

public class Servicio {

    private int id;
    private String nombre;
    private Dependencia dependencia;
    private int prioridad;

    public Servicio(String nombre, Dependencia dependencia, int prioridad) {
        this.nombre = nombre;
        this.dependencia = dependencia;
        this.prioridad = prioridad;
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

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }
}
