package estructuras.enlazadas.simple;

public class ListaEnlazadaSimple <K,V> {

    private int size;
    private NodoClaveValor<K,V> inicio;

    public ListaEnlazadaSimple() {
        size = 0;
        inicio = null;
    }

    public V buscar (K clave){
        if (inicio == null) return null;
        NodoClaveValor <K,V> i = inicio;
        do{
            if (i.getClave().equals(clave)) return i.getValor();
            i = i.getSiguiente();
        }while (i != null);
        return null;
    }

    private NodoClaveValor<K,V> buscarNodo (K clave){
        if (inicio == null) return null;
        NodoClaveValor <K,V> i = inicio;
        do{
            if (i.getClave().equals(clave)) return i;
            i = i.getSiguiente();
        }while (i != null);
        return null;
    }

    public int insertar (NodoClaveValor<K,V> nuevo){
        if (inicio == null){
            inicio = nuevo;
            size++;
            return 1;
        }
        else {
            NodoClaveValor<K,V> nodoEncontrado = buscarNodo(nuevo.getClave());
            if (nodoEncontrado == null){
                nuevo.setSiguiente(inicio);
                inicio = nuevo;
                size++;
                return 1;
            }else {
                nodoEncontrado.setValor(nuevo.getValor());
                return 0;
            }
        }
    }

    public NodoClaveValor<K,V>[] recorrer (){
        if (inicio == null) return (NodoClaveValor<K, V>[]) new NodoClaveValor[0];
        NodoClaveValor<K,V> [] retorno = (NodoClaveValor<K, V>[]) new NodoClaveValor[size];
        NodoClaveValor<K,V> iterador = inicio;
        for (int i = size-1; i >= 0; i--) {
            retorno[i] = iterador;
            iterador = iterador.getSiguiente();
        }
        return retorno;
    }
}
