package estructuras.enlazadas.circular;

import estructuras.enlazadas.doble.NodoDoble;

public class NodoSimple<Tipo> {

    private Tipo dato;
    private NodoSimple<Tipo> next;

    public NodoSimple(Tipo dato) {
        this.dato = dato;
        this.next = null;
    }

    public Tipo getDato() {
        return dato;
    }

    public void setDato(Tipo dato) {
        this.dato = dato;
    }

    public NodoSimple<Tipo> getNext() {
        return next;
    }

    public void setNext(NodoSimple<Tipo> next) {
        this.next = next;
    }
}