package solicitudes;

import gestion.enums.EstadoSolicitud;

import java.time.LocalDate;

public class Solicitud {

    private int idSolicitud;
    private final int idEstudianteSolicita;
    private final LocalDate fechaSolicitud;
    private final Servicio servicio;
    private int prioridad = 0;
    private Ventanilla ventanilla;
    private Integer idPersonalAtiende;
    private LocalDate fechaAtencion;
    private EstadoSolicitud estado;
    private String descripcion;

    public Solicitud(int idEstudianteSolicita, LocalDate fechaSolicitud,
                     Servicio servicio, String descripcion) {
        validarFechaSolicitud(fechaSolicitud);
        validarDescripcion(descripcion);
        validarServicio(servicio);
        this.idEstudianteSolicita = idEstudianteSolicita;
        this.fechaSolicitud = fechaSolicitud;
        this.servicio = servicio;
        this.prioridad = servicio.getPrioridad();
        this.ventanilla = null;
        this.idPersonalAtiende = null;
        this.fechaAtencion = null;
        this.descripcion = descripcion;
        this.estado = EstadoSolicitud.PENDIENTE;
    }

    public void validarFechaSolicitud(LocalDate fechaSolicitud){
        if (fechaSolicitud == null) throw new IllegalArgumentException("Fecha de solicitud no puede ser null");
        if (fechaSolicitud.isAfter(LocalDate.now())) throw new IllegalArgumentException("Fecha de solicitud no puede ser futura");

    }

    public void validarDescripcion(String descripcion){
        if (descripcion == null || descripcion.isBlank()) throw new IllegalArgumentException("Debe tener descripción");
    }

    public void validarServicio(Servicio servicio){
        if (servicio == null) throw new IllegalArgumentException("Servicio no puede ser null");
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public int getIdEstudianteSolicita() {
        return idEstudianteSolicita;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public Ventanilla getVentanilla() {
        return ventanilla;
    }

    public void setVentanilla(Ventanilla ventanilla) {
        this.ventanilla = ventanilla;
    }

    public Integer getIdPersonalAtiende() {
        return idPersonalAtiende;
    }

    public void setIdPersonalAtiende(Integer idPersonalAtiende) {
        this.idPersonalAtiende = idPersonalAtiende;
    }

    public LocalDate getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(LocalDate fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
