package solicitudes;

import gestion.enums.Dependencia;

public class Ventanilla {

    int id;
    Servicio servicio;
    Solicitud[] cola;

    public Ventanilla(Servicio servicio) {
        this.servicio = servicio;
    }

    public Dependencia getDependencia() {
        return servicio.getDependencia();
    }

    public Solicitud[] getCola() {
        return cola;
    }

    public void setCola(Solicitud[] cola) {
        this.cola = cola;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
