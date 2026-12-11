package gestion;

public class GeneradorId {

    private int siguiente;

    public GeneradorId(int inicio) {
        this.siguiente = inicio;
    }

    public int getSiguienteId (){
        return siguiente++;
    }
}
