package estructuras.enlazadas.doble;

public class NodoDoble<Tipo> {

    private Tipo dato;
    private NodoDoble<Tipo> prev;
    private NodoDoble<Tipo> next;

    public NodoDoble(Tipo dato) {
        this.dato = dato;
        this.prev = null;
        this.next = null;
    }

    public Tipo getDato() {
        return dato;
    }

    public void setDato(Tipo dato) {
        this.dato = dato;
    }

    public NodoDoble<Tipo> getPrev() {
        return prev;
    }

    public void setPrev(NodoDoble<Tipo> prev) {
        this.prev = prev;
    }

    public NodoDoble<Tipo> getNext() {
        return next;
    }

    public void setNext(NodoDoble<Tipo> next) {
        this.next = next;
    }
}
