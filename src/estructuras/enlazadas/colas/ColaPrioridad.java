package estructuras.enlazadas.colas;

public class ColaPrioridad <T>{

    private NodoSimplePrio<T> inicio;
    private NodoSimplePrio<T> fin;

    public ColaPrioridad(){
        this.inicio = null;
    }

    public void encolar(T valor, int prioridad){
        NodoSimplePrio<T> nuevo = new NodoSimplePrio<>(valor, prioridad);
        if(inicio == null){
            inicio = nuevo;
        } else {
            NodoSimplePrio<T> nodoI = inicio;
            NodoSimplePrio<T> nodoPrev = null;

            while (nodoI != null && nodoI.getPrioridad() >= prioridad) {
                nodoPrev = nodoI;
                nodoI = nodoI.getSiguiente();
            }

            if (nodoI == null) {
                nodoPrev.setSiguiente(nuevo);
            } else if (nodoPrev == null) {
                nuevo.setSiguiente(inicio);
                inicio = nuevo;
            } else {
                nodoPrev.setSiguiente(nuevo);
                nuevo.setSiguiente(nodoI);
            }
        }
    }

    public T desencolar(){
        NodoSimplePrio<T> nodo = inicio;

        if (inicio == null)return null;
        if (inicio.getSiguiente() == null){
            inicio = null;
        } else  {
            inicio = inicio.getSiguiente();
        }
        return nodo.getValor();
    }

    public T verSiguiente(){
        if  (inicio == null)return null;
        return inicio.getValor();
    }

    public T eliminar(T valor){
        NodoSimplePrio<T> nodoE = inicio;
        NodoSimplePrio<T> nodoPrev = null;
        while (nodoE != null && !nodoE.getValor().equals(valor)){
            nodoPrev  = nodoE;
            nodoE = nodoE.getSiguiente();
        }
        if (nodoE == null) return null;
        if (nodoPrev == null) {
            inicio = nodoE.getSiguiente();
            nodoE.setSiguiente(null);
            return nodoE.getValor();
        }
        nodoPrev.setSiguiente(nodoE.getSiguiente());
        nodoE.setSiguiente(null);
        return nodoE.getValor();
    }

    public int posicion(T valor){
        NodoSimplePrio<T> nodo = inicio;
        int posicion = 0;
        while (nodo != null){
            posicion++;
            if (nodo.getValor().equals(valor)) break;
            nodo = nodo.getSiguiente();
        }
        if (nodo == null) return 0;
        return posicion;
    }
}
