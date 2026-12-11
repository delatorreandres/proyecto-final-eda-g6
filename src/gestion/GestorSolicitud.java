package gestion;

import estructuras.TablaHash;
import estructuras.enlazadas.doble.ListaEnlazadaDoble;
import solicitudes.Solicitud;

public class GestorSolicitud {

    private final ListaEnlazadaDoble<Solicitud> listaDoble;
    private final TablaHash<Integer, Solicitud> hashId;
    private final GeneradorId generadorId;

    public GestorSolicitud(){this(1);}

    public GestorSolicitud(int inicioId) {
        this.listaDoble = new ListaEnlazadaDoble<>();
        this.hashId = new TablaHash<>();
        this.generadorId = new GeneradorId(inicioId);
    }

    public void registrar(Solicitud s){
        int id = generadorId.getSiguienteId();
        s.setIdSolicitud(id);
        listaDoble.insertarFinal(s);
        hashId.insertar(id,s);
    }

    public Solicitud buscarHashPorId(int id){
        return hashId.buscar(id);
    }

    public void modificarDescripcion(int id,String descN){
        Solicitud s = buscarHashPorId(id);
        if (s == null) throw new IllegalArgumentException("Solicitud inexistente");
        s.setDescripcion(descN);
    }


}
