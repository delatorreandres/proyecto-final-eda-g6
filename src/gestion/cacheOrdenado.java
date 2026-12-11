package gestion;

import gestion.enums.CampoBuscar;
import gestion.enums.FiltroBusqueda;

public class cacheOrdenado <T> {

    private T[] cache;
    private boolean valido;
    private CampoBuscar ordenadoPor;
    private FiltroBusqueda filtro;

    public cacheOrdenado(T[] cache, CampoBuscar ordenadoPor, FiltroBusqueda filtro) {
        this.cache = cache;
        this.ordenadoPor = ordenadoPor;
        this.filtro = filtro;
        this.valido = true;
    }

    public T[] getCache() {
        return cache;
    }

    public void setCache(T[] cache) {
        this.cache = cache;
    }

    public boolean isValido() {
        return valido;
    }

    public void setValido(boolean valido) {
        this.valido = valido;
    }

    public CampoBuscar getOrdenadoPor() {
        return ordenadoPor;
    }

    public void setOrdenadoPor(CampoBuscar ordenadoPor) {
        this.ordenadoPor = ordenadoPor;
    }

    public FiltroBusqueda getFiltro() {
        return filtro;
    }

    public void setFiltro(FiltroBusqueda filtro) {
        this.filtro = filtro;
    }
}
