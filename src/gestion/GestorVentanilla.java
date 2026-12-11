package gestion;

import estructuras.ArregloDinamico;

public class GestorVentanilla {

    private final ArregloDinamico<CirculoServicio> arregloCirculoServicio;
    private final GeneradorId generadorIdVentanilla;
    private final GeneradorId generadorIdServicio;

    public GestorVentanilla(ArregloDinamico<CirculoServicio> arregloCirculoServicio, GeneradorId generadorIdVentanilla, GeneradorId generadorIdServicio) {
        this.arregloCirculoServicio = arregloCirculoServicio;
        this.generadorIdVentanilla = generadorIdVentanilla;
        this.generadorIdServicio = generadorIdServicio;
    }


}
