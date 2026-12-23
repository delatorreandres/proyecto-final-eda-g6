package gestion;

import estructuras.ArregloDinamico;
import estructuras.TablaHash;
import estructuras.enlazadas.circular.ListaEnlazadaCircular;
import gestion.enums.Dependencia;
import gestion.enums.EstadoSolicitud;
import solicitudes.Servicio;
import solicitudes.Solicitud;
import solicitudes.Ventanilla;
import usuarios.Personal;

public class GestorVentanilla {

    private final ArregloDinamico<CirculoServicio> arregloCirculoServicio;
    private final TablaHash<Integer, CirculoServicio> hashIdServicio;
    private final GeneradorId generadorIdVentanilla;
    private final GeneradorId generadorIdServicio;

    public GestorVentanilla(){this(1,1);}

    public GestorVentanilla(int inicioVentanilla, int inicioServicio) {
        this.arregloCirculoServicio = new ArregloDinamico<>();
        this.hashIdServicio = new TablaHash<>();
        this.generadorIdVentanilla = new GeneradorId(inicioVentanilla);
        this.generadorIdServicio = new GeneradorId(inicioServicio);
    }

    public void nuevoServicio(String nombre, Dependencia dep, int prioridad){
        Servicio serv = new Servicio(nombre,dep, prioridad);
        serv.setId(generadorIdServicio.getSiguienteId());
        Ventanilla vent = new Ventanilla(serv);
        vent.setId(generadorIdVentanilla.getSiguienteId());
        ListaEnlazadaCircular<Ventanilla> circleList = new ListaEnlazadaCircular<>(vent);
        CirculoServicio circlServ = new CirculoServicio(serv, circleList);
        arregloCirculoServicio.insertar(circlServ);
        hashIdServicio.insertar(serv.getId(),circlServ);
    }

    public Servicio[] listarServicios(){
        int total = arregloCirculoServicio.getSize();
        Servicio[] servicios = new Servicio[total];
        for (int i = 0; i < total; i++) {
            servicios[i] = arregloCirculoServicio.obtener(i).getServicio();
        }
        return servicios;
    }

    public CirculoServicio circuloServicioPorId(int id){
        return hashIdServicio.buscar(id);
    }

    public Servicio[] serviciosPorDependencia(Dependencia dep){
        if (dep == null) throw new IllegalArgumentException("Dependencia no puede ser null");
        Servicio[] servicios = listarServicios();
        int count = 0;
        for (Servicio servicio : servicios){
            if (servicio.getDependencia().equals(dep)) count++;
        }

        Servicio[] retorno = new Servicio[count];
        count=0;
        for (Servicio servicio : servicios){
            if (servicio.getDependencia().equals(dep)){
                retorno[count] = servicio;
                count++;
            }
        }

        return retorno;
    }

    public void agregarVentanilla (Servicio s){
        if (s == null) throw new IllegalArgumentException("Servicio no puede ser null");
        CirculoServicio circle = hashIdServicio.buscar(s.getId());
        if (circle == null) throw new IllegalArgumentException("Servicio no encontrado");
        Ventanilla vent = new Ventanilla(s);
        vent.setId(generadorIdVentanilla.getSiguienteId());
        circle.getCirculo().insertar(vent);
    }

    public void asignarVentanilla(Solicitud s){
        if (s == null) throw new IllegalArgumentException("Solicitud no puede ser null");
        CirculoServicio circle = circuloServicioPorId(s.getServicio().getId());
        if (circle == null) throw new IllegalArgumentException("Servicio no encontrado");

        Ventanilla vent = circle.getCirculo().siguiente();
        vent.enqueue(s);
        s.setVentanilla(vent);
        s.setEstado(EstadoSolicitud.ASIGNADO);
    }

    public Solicitud obtenerSiguientePorServicio(Servicio serv, Personal p) {
        if (serv == null) throw new IllegalArgumentException("Servicio no puede ser null");
        if (p == null) throw new IllegalArgumentException("Personal no puede ser null");
        if (!p.getArea().equals(serv.getDependencia())) throw new IllegalArgumentException("Personal de otra dependencia");
        CirculoServicio circle = circuloServicioPorId(serv.getId());
        if (circle == null) throw new IllegalArgumentException("Servicio no encontrado");
        Ventanilla ref =  circle.getCirculo().actual();
        Ventanilla vent;
        Solicitud obtenida;
        do{
            vent = circle.getCirculo().siguiente();
            obtenida = vent.dequeue();
            if (vent.equals(ref)) break;
        } while (obtenida == null);

        return obtenida;
    }

    public Solicitud obtenerSiguientePorDependencia(Dependencia dep, Personal p) {
        if (dep == null) throw new IllegalArgumentException("Dependencia no puede ser null");
        if (p == null) throw new IllegalArgumentException("Personal no puede ser null");
        if (!p.getArea().equals(dep)) throw new IllegalArgumentException("Personal de otra dependencia");
        Ventanilla prioritaria = null;
        for (int i = 0; i < arregloCirculoServicio.getSize(); i++) {
            if (!arregloCirculoServicio.obtener(i).getServicio().getDependencia().equals(dep)) continue;
            Ventanilla ventInicio = arregloCirculoServicio.obtener(i).getCirculo().actual();
            Ventanilla ventanilla = arregloCirculoServicio.obtener(i).getCirculo().actual();

            do{
                Solicitud peek = ventanilla.peek();
                if (peek != null && (prioritaria == null || peek.getPrioridad() > prioritaria.peek().getPrioridad())) {
                    prioritaria = ventanilla;
                }
                ventanilla = arregloCirculoServicio.obtener(i).getCirculo().siguiente();
            } while (!ventanilla.equals(ventInicio));
        }
        if (prioritaria == null) return null;
        return prioritaria.dequeue();
    }

    public void eliminarDeCola (Solicitud s){
        if (s == null) throw new IllegalArgumentException("Solicitud no puede ser null");
        CirculoServicio circulo = circuloServicioPorId(s.getServicio().getId());
        if (circulo == null) throw new IllegalArgumentException("Servicio no encontrado");
        Ventanilla ref = circulo.getCirculo().actual();
        Ventanilla actual = circulo.getCirculo().actual();

        do {
            actual.eliminar(s);
            actual = circulo.getCirculo().siguiente();
        } while (!actual.equals(ref));
    }

    public int posicionEnCola (Solicitud s){
        if (s == null) throw new IllegalArgumentException("Solicitud no puede ser null");
        CirculoServicio circulo = circuloServicioPorId(s.getServicio().getId());
        if (circulo == null) throw new IllegalArgumentException("Servicio no encontrado");
        Ventanilla ref = circulo.getCirculo().actual();
        Ventanilla actual = circulo.getCirculo().actual();

        int pos = 0;

        do {
            int actualPos = actual.getPos(s);
            if (actualPos != 0) pos  = actualPos;
            actual = circulo.getCirculo().siguiente();
        } while (!actual.equals(ref));

        return pos;
    }
}
