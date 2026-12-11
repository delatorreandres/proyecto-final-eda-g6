package gestion;

import algoritmos.busqueda.BusquedaLineal;
import algoritmos.ordenamiento.Ordenamiento;
import estructuras.ArregloDinamico;
import estructuras.TablaHash;
import gestion.enums.Algoritmo;
import gestion.enums.CampoBuscar;
import gestion.enums.Dependencia;
import gestion.enums.FiltroBusqueda;
import usuarios.Estudiante;
import usuarios.Persona;
import usuarios.Personal;
import usuarios.TipoUsuario;

import java.util.Comparator;

public class GestorPersona {

    private final ArregloDinamico<Persona> arregloRegistros;
    private final TablaHash<Integer,Persona> hashId;
    private final TablaHash<String, Persona> hashCi;
    //los ids empiezan en 1
    private final GeneradorId generadorId;
    private cacheOrdenado<Persona> cache;

    public GestorPersona(){this(1);}

    public GestorPersona(int inicioId) {
        this.arregloRegistros = new  ArregloDinamico<>();
        this.hashId = new TablaHash<>();
        this.hashCi = new TablaHash<>();
        this.generadorId = new GeneradorId(inicioId);
        this.cache = new cacheOrdenado<>(null, null, null);
    }

    public void registrar (Persona p){
        if (hashCi.buscar(p.getCi()) != null){
            throw new IllegalArgumentException("La cédula debe ser única");
        }
        int id = generadorId.getSiguienteId();
        p.setId(id);
        arregloRegistros.insertar(p);
        hashCi.insertar(p.getCi(),p);
        hashId.insertar(id,p);
        cache.setValido(false);
    }

    public Persona buscarHashPorId(int id){
        return hashId.buscar(id);
    }

    public Persona buscarHashPorCi(String ci){
        return hashCi.buscar(ci);
    }

    public void modificarNombres(int id,String nombresN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        p.setNombres(nombresN);
    }

    public void modificarApellidos(int id,String apellidosN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        p.setApellidos(apellidosN);
    }

    public void modificarEmail(int id,String emailN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        p.setEmail(emailN);
    }

    public void modificarTelefono(int id,String telefonoN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        p.setTelefono(telefonoN);
    }

    public void modificarCarrera(int id, String carreraN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        if (!(p instanceof Estudiante e)) throw new IllegalArgumentException("Usuario y campo erróneos");
        e.setCarrera(carreraN);
    }

    public void modificarSemestre(int id, int semestreN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        if (!(p instanceof Estudiante e)) throw new IllegalArgumentException("Usuario y campo erróneos");
        e.setSemestre(semestreN);
    }

    public void modificarArea(int id, Dependencia areaN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        if (!(p instanceof Personal per)) throw new IllegalArgumentException("Usuario y campo erróneos");
        per.setArea(areaN);
    }

    public void modificarCargo(int id, String cargoN){
        Persona p = buscarHashPorId(id);
        if (p == null) throw new IllegalArgumentException("Usuario inexistente");
        if (!(p instanceof Personal per)) throw new IllegalArgumentException("Usuario y campo erróneos");
        per.setCargo(cargoN);
    }

    public <K> Persona busquedaLineal(CampoBuscar campo, FiltroBusqueda filtro, K valorBuscar){
        if (campo == null) throw new IllegalArgumentException("El campo de búsqueda no puede ser null");
        if (filtro == null) throw new IllegalArgumentException("El filtro de búsqueda no puede ser null");

        Persona[] personas;
        switch (filtro){
            case TODOS -> personas = listarTodo();
            case ACTIVO -> personas = listarActivos();
            default -> throw new IllegalArgumentException("Error de filtro");
        }
        switch (campo){
            case ID -> {
                return BusquedaLineal.busquedaLineal((int) valorBuscar,personas,Persona::getId);
            }
            case CI -> {
                return BusquedaLineal.busquedaLineal((String) valorBuscar,personas,Persona::getCi);
            }
            case NOMBRES -> {
                return BusquedaLineal.busquedaLineal((String) valorBuscar,personas,Persona::getNombres);
            }
            case APELLIDOS -> {
                return BusquedaLineal.busquedaLineal((String) valorBuscar,personas,Persona::getApellidos);
            }
            default -> throw new IllegalArgumentException("Error de campo");
        }
    }

    public <K> Persona[] busquedaLineaMulti(CampoBuscar campo,FiltroBusqueda filtro, K valorBuscar){
        if (campo == null) throw new IllegalArgumentException("El campo de búsqueda no puede ser null");
        if (filtro == null) throw new IllegalArgumentException("El filtro de búsqueda no puede ser null");

        Persona[] personas;
        switch (filtro){
            case TODOS -> personas = listarTodo();
            case ACTIVO -> personas = listarActivos();
            default -> throw new IllegalArgumentException("Error de filtro");
        }
        switch (campo){
            case NOMBRES -> {
                return BusquedaLineal.busquedaLinealMulti((String) valorBuscar,personas,Persona::getNombres,String.CASE_INSENSITIVE_ORDER);
            }
            case APELLIDOS -> {
                return BusquedaLineal.busquedaLinealMulti((String) valorBuscar,personas,Persona::getApellidos, String.CASE_INSENSITIVE_ORDER);
            }
            default -> throw new IllegalArgumentException("Error de campo");
        }
    }

    public <K> Persona busquedaBinaria(CampoBuscar campo, FiltroBusqueda filtro, K valorBuscar, Algoritmo algoritmo){
        if (campo == null) throw new IllegalArgumentException("El campo de búsqueda no puede ser null");
        if (filtro == null) throw new IllegalArgumentException("El filtro de búsqueda no puede ser null");
        if (algoritmo == null) throw new IllegalArgumentException("El algoritmo de ordenamiento no puede ser null");

        Persona[] personas;

        if (cache == null || !cache.isValido() || !cache.getFiltro().equals(filtro) || !cache.getOrdenadoPor().equals(campo)){
            switch (filtro){
                case TODOS -> personas = listarTodo();
                case ACTIVO -> personas = listarActivos();
                default -> throw new IllegalArgumentException("Error de filtro");
            }
            Comparator<Persona> cmp = switch (campo){
                case ID -> Comparator.comparing(Persona::getId);
                case CI -> Comparator.comparing(Persona::getCi);
                case NOMBRES -> Comparator.comparing(Persona::getNombres);
                case APELLIDOS -> Comparator.comparing(Persona::getApellidos);
                default -> throw new IllegalArgumentException("Error de campo");
            };
            switch (algoritmo){
                case BUBBLE -> Ordenamiento.bubbleSort(personas,cmp);
                case INSERT -> Ordenamiento.insertSort(personas,cmp);
                case MERGE -> Ordenamiento.mergeSort(personas,cmp);
            }
            cache = new cacheOrdenado<>(personas,campo,filtro);
        } else personas = cache.getCache();

        switch (campo){
            case ID -> {
                return BusquedaLineal.busquedaLineal((int) valorBuscar,personas,Persona::getId);
            }
            case CI -> {
                return BusquedaLineal.busquedaLineal((String) valorBuscar,personas,Persona::getCi);
            }
            case NOMBRES -> {
                return BusquedaLineal.busquedaLineal((String) valorBuscar,personas,Persona::getNombres);
            }
            case APELLIDOS -> {
                return BusquedaLineal.busquedaLineal((String) valorBuscar,personas,Persona::getApellidos);
            }
            default -> throw new IllegalArgumentException("Error de campo");
        }
    }

    public Persona[] listarTodo() {
        int total = arregloRegistros.getSize();
        Persona[] personas = new Persona[total];
        for (int i = 0; i < total; i++) {
            personas[i] = arregloRegistros.obtener(i);
        }
        return personas;
    }

    public Persona[] listarActivos() {
        int total = arregloRegistros.getSize();
        int activos = 0;
        for (int i = 0; i < total; i++) {
            if (arregloRegistros.obtener(i).isActivo()) activos++;
        }
        Persona[] personas = new Persona[activos];
        int j = 0;
        for (int i = 0; i < total; i++) {
            Persona p = arregloRegistros.obtener(i);
            if (p.isActivo()){
                personas[j] = p;
                j++;
            }
        }
        return personas;
    }


}
