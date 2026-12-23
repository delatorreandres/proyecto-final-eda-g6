package estructuras.enlazadas.colas;

public class NodoSimplePrio<T>{

    private T valor;
    private int prioridad;
    private NodoSimplePrio<T> siguiente;

    public NodoSimplePrio(T valor, int prioridad){
        this.valor = valor;
        this.prioridad = prioridad;
        this.siguiente = null;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public NodoSimplePrio<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoSimplePrio<T> siguiente) {
        this.siguiente = siguiente;
    }
}
