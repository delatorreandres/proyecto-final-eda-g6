package estructuras.enlazadas.circular;

public class ListaEnlazadaCircular<T> {

    private NodoSimple<T> actual;
    private int size;

    public ListaEnlazadaCircular(T inicio) {
        this.actual = new NodoSimple<>(inicio);
        this.actual.setNext(this.actual);
        size = 1;
    }

    public void insertar(T nuevo){
        NodoSimple<T> nodo = new NodoSimple<>(nuevo);
        nodo.setNext(actual.getNext());
        actual.setNext(nodo);
        size++;
    }

    public T actual(){
        return actual.getDato();
    }
    public T siguiente () {
        actual = actual.getNext();
        return actual();
    }

    public int getSize() {
        return size;
    }

    //TODO: recorrer() y eliminar(), para funciones de administración
}
