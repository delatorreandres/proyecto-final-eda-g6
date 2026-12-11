package estructuras.enlazadas.simple;

public class NodoClaveValor<K,V> {

    private K clave;
    private V valor;
    private NodoClaveValor<K,V> siguiente;

    public NodoClaveValor(Object clave, Object valor) {
        this.clave = (K) clave;
        this.valor = (V) valor;
    }

    public K getClave() {
        return clave;
    }

    public void setClave(K clave) {
        this.clave = clave;
    }

    public V getValor() {
        return valor;
    }

    public void setValor(V valor) {
        this.valor = valor;
    }

    public NodoClaveValor<K, V> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoClaveValor<K, V> siguiente) {
        this.siguiente = siguiente;
    }
}
