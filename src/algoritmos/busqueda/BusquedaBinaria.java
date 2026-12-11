package algoritmos.busqueda;

import java.util.function.Function;

public class BusquedaBinaria {

    public static <T,K extends Comparable<K>> T busquedaBinaria (K valorBuscar, T[] array, Function<T,K> extractorValor){
        if (array == null) return null;
        int izq = 0;
        int der = array.length-1;
        while (izq <= der){
            int medio = izq + (der-izq)/2;
            //if (personas[medio].getId() == idBuscar) return personas[medio]
            if (valorBuscar.compareTo(extractorValor.apply(array[medio])) == 0) return array[medio];
            //if (idBuscar < personas[medio].getId())
            else if (valorBuscar.compareTo(extractorValor.apply(array[medio])) < 0) {
                der = medio - 1;
            } else {
                izq = medio + 1;
            }
        }
        return null;
    }

}
