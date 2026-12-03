public class ArregloDinamico <Tipo> {

    private Tipo[] datos;
    private int size;
    private int capacidad;

    public ArregloDinamico(){
        this.capacidad = 1;
        this.size = 0;
        this.datos = (Tipo[]) new Object[capacidad];
    }

    public ArregloDinamico(int capacidad) {
        if (capacidad <= 0){
            throw new IllegalArgumentException("Capacidad de arreglo no puede ser menor a 1");
        }
        this.capacidad = capacidad;
        this.size = 0;
        this.datos = (Tipo[]) new Object[capacidad];
    }

    public void insertar(Tipo dato){
        if (size == capacidad) redimensionar();
        datos[size] = dato;
        size++;
    }

    public int getCapacidad(){
        return capacidad;
    }

    public int getSize() {
        return size;
    }

    public Tipo obtener(int pos){
        if (pos < 0 || pos >= size) return null;
        return datos[pos];
    }

    private void redimensionar(){
        capacidad = capacidad * 2;
        Tipo[] prevDatos = datos;
        datos = (Tipo[]) new Object[capacidad];
        System.arraycopy(prevDatos,0,datos,0,size);
        /*
        ! arraycopy es equivalente a:

        for (int i = 0; i < size; i++) {
            datos[i] = prevDatos[i];
        }
        */
    }
}
