package solicitudes;

import estructuras.enlazadas.colas.ColaPrioridad;
import gestion.enums.Dependencia;

public class Ventanilla {

    private int id;
    private Servicio servicio;
    private ColaPrioridad<Solicitud> colaPrioridad;

    public Ventanilla(Servicio servicio) {
        this.servicio = servicio;
        colaPrioridad = new ColaPrioridad<>();
    }

    public Dependencia getDependencia() {
        return servicio.getDependencia();
    }

    public void enqueue(Solicitud s){
        colaPrioridad.encolar(s,s.getPrioridad());
    }

    public Solicitud dequeue (){
        return colaPrioridad.desencolar();
    }

    public Solicitud peek (){
        return colaPrioridad.verSiguiente();
    }

    public Solicitud eliminar (Solicitud s){
        return colaPrioridad.eliminar(s);
    }

    public int getPos (Solicitud s){
        return colaPrioridad.posicion(s);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
