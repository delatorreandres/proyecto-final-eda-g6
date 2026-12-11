package gestion;

import estructuras.enlazadas.circular.ListaEnlazadaCircular;
import solicitudes.Servicio;
import solicitudes.Ventanilla;

public class CirculoServicio {

    private final Servicio servicio;
    private final ListaEnlazadaCircular<Ventanilla> circulo;

    public CirculoServicio(Servicio servicio, ListaEnlazadaCircular<Ventanilla> circulo) {
        this.servicio = servicio;
        this.circulo = circulo;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public ListaEnlazadaCircular<Ventanilla> getCirculo() {
        return circulo;
    }
}
