package gestion;

import estructuras.TablaHash;
import estructuras.enlazadas.doble.ListaEnlazadaDoble;
import gestion.enums.Dependencia;
import gestion.enums.EstadoSolicitud;
import solicitudes.Servicio;
import solicitudes.Solicitud;
import usuarios.Estudiante;
import usuarios.Persona;
import usuarios.Personal;
import usuarios.TipoUsuario;

import java.time.LocalDate;

public class GestorSolicitud {

    private final ListaEnlazadaDoble<Solicitud> listaDoble;
    private final TablaHash<Integer, Solicitud> hashId;
    private final GeneradorId generadorId;
    private final GestorVentanilla gestorVentanilla;
    private final GestorPersona gestorPersona;

    public GestorSolicitud(GestorVentanilla gv, GestorPersona gp){this(1,gv,gp);}

    public GestorSolicitud(int inicioId, GestorVentanilla gv, GestorPersona gp) {
        this.listaDoble = new ListaEnlazadaDoble<>();
        this.hashId = new TablaHash<>();
        this.generadorId = new GeneradorId(inicioId);
        this.gestorVentanilla = gv;
        this.gestorPersona = gp;
    }

    public Solicitud registrar(int idEst, Servicio s, String desc){
        Persona p = gestorPersona.buscarHashPorId(idEst);
        if (p == null || p.getTipo() != TipoUsuario.ESTUDIANTE) throw new IllegalArgumentException("Estudiante no existe");
        if (s == null) throw new IllegalArgumentException("Servicio inexistente");
        if(gestorVentanilla.circuloServicioPorId(s.getId()) == null) throw new IllegalArgumentException("Servicio inexistente");
        Estudiante est = (Estudiante) p;
        Solicitud solicitud = new Solicitud(idEst,LocalDate.now(),s,desc);
        int id = generadorId.getSiguienteId();
        solicitud.setIdSolicitud(id);
        solicitud.setPrioridad(solicitud.getPrioridad()+est.getPrioridadBase());
        listaDoble.insertarFinal(solicitud);
        hashId.insertar(id,solicitud);
        gestorVentanilla.asignarVentanilla(solicitud);
        return solicitud;
    }

    public Solicitud buscarHashPorId(int id){
        return hashId.buscar(id);
    }

    public void modificarDescripcion(int id,String descN){
        Solicitud s = buscarHashPorId(id);
        if (s == null) throw new IllegalArgumentException("Solicitud inexistente");
        s.setDescripcion(descN);
    }

    public void atender (Solicitud solicitud, Personal personal){
        if (solicitud == null) throw new IllegalArgumentException("Solicitud inexistente");
        if (personal == null) throw new IllegalArgumentException("Personal inexistente");
        if (!personal.getArea().equals(solicitud.getServicio().getDependencia())) throw new IllegalArgumentException("Personal de otra dependencia");
        if (!solicitud.getEstado().equals(EstadoSolicitud.ASIGNADO)) throw new IllegalArgumentException("Solicitud no está en estado asignado");
        solicitud.setIdPersonalAtiende(personal.getId());
        solicitud.setEstado(EstadoSolicitud.ATENDIENDO);
        solicitud.setFechaAtencion(LocalDate.now());
    }

    public Solicitud atenderSiguiente (Dependencia dep, Personal personal){
        Solicitud solicitud = gestorVentanilla.obtenerSiguientePorDependencia(dep,personal);
        if (solicitud != null) atender(solicitud,personal);
        return solicitud;
    }

    public Solicitud atenderSiguiente (Servicio ser, Personal personal){
        Solicitud solicitud = gestorVentanilla.obtenerSiguientePorServicio(ser,personal);
        if (solicitud != null) atender(solicitud,personal);
        return solicitud;
    }

    public void resolverAtencion (Solicitud solicitud){
        if (solicitud == null) throw new IllegalArgumentException("Solicitud inexistente");
        if (solicitud.getEstado() == EstadoSolicitud.ATENDIENDO){
            solicitud.setEstado(EstadoSolicitud.ATENDIDO);
        }
    }

    public Solicitud derivarSolicitud (Solicitud solicitud, Servicio nuevoServicio){
        if (solicitud == null) throw new IllegalArgumentException("Solicitud inexistente");
        if (nuevoServicio == null) throw new IllegalArgumentException("Servicio inexistente");
        if(gestorVentanilla.circuloServicioPorId(nuevoServicio.getId()) == null) throw new IllegalArgumentException("Servicio inexistente");
        if (!solicitud.getEstado().equals(EstadoSolicitud.ATENDIENDO)) throw new IllegalArgumentException("Solicitud no está en estado atendiendo");
        solicitud.setEstado(EstadoSolicitud.DERIVADO);
        return registrar(solicitud.getIdEstudianteSolicita(), nuevoServicio, "Derivación de solicitud con ID: "+solicitud.getIdSolicitud());
    }

    public void cancelarSolicitud (Solicitud solicitud){
        if (solicitud == null) throw new IllegalArgumentException("Solicitud inexistente");
        if (solicitud.getEstado() == EstadoSolicitud.PENDIENTE ||
                solicitud.getEstado() == EstadoSolicitud.ASIGNADO ||
                solicitud.getEstado() == EstadoSolicitud.ATENDIENDO ){
            solicitud.setEstado(EstadoSolicitud.CANCELADO);
            gestorVentanilla.eliminarDeCola(solicitud);
        }
    }
}
