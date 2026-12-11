package estructuras.enlazadas.doble;

import java.util.Objects;
import java.util.function.Predicate;

public class ListaEnlazadaDoble <Tipo> {

    private NodoDoble<Tipo> inicio;
    private NodoDoble<Tipo> fin;
    private int size;

    public ListaEnlazadaDoble() {
        inicio = null;
        fin = null;
        size = 0;
    }

    public void insertarInicio(Tipo dato){
        NodoDoble<Tipo> nodo = new NodoDoble<>(dato);
        if (size == 0){
            fin = nodo;
        } else {
            inicio.setPrev(nodo);
            nodo.setNext(inicio);
        }
        inicio = nodo;
        size++;
    }

    public void insertarFinal(Tipo dato){
        NodoDoble<Tipo> nodo = new NodoDoble<>(dato);
        if (size == 0){
            inicio = nodo;
        } else {
            fin.setNext(nodo);
            nodo.setPrev(fin);
        }
        fin = nodo;
        size++;
    }

    public int getSize() {
        return size;
    }

    public Tipo buscar (Predicate<Tipo> filtro){
        Objects.requireNonNull(filtro);
        if (inicio == null) return null;
        NodoDoble<Tipo> nodoI = inicio;
        do {
            if (filtro.test(nodoI.getDato())) return nodoI.getDato();
            nodoI = nodoI.getNext();
        } while (nodoI != null);
        return null;
    }

    public Tipo[] buscarMulti (Predicate<Tipo> filtro){
        Objects.requireNonNull(filtro);
        if (inicio == null) return null;

        int count = 0;
        NodoDoble<Tipo> nodoI = inicio;

        do {
            if (filtro.test(nodoI.getDato())) count++;
            nodoI = nodoI.getNext();
        } while (nodoI != null);

        if (count == 0) return null;

        Tipo[] retorno = (Tipo[]) new Object[count];
        nodoI = inicio;
        int i = 0;
        do {
            if (filtro.test(nodoI.getDato())){
                retorno[i] = nodoI.getDato();
                i++;
            }
            nodoI = nodoI.getNext();
        } while (nodoI != null);

        return retorno;
    }
}
