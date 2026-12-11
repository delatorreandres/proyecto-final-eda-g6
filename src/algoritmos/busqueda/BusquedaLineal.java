package algoritmos.busqueda;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;

public class BusquedaLineal {

    public static <T,K extends Comparable<K>> T busquedaLineal (K valorBuscar, T[] array, Function<T,K> extractorValor){
        if (array == null) return null;
        for (T elemento : array) {
            if (extractorValor.apply(elemento).compareTo(valorBuscar) == 0) return elemento;
        }
        return null;
    }

    public static <T,K extends Comparable<K>> T[] busquedaLinealMulti (K valorBuscar, T[] array, Function<T,K> extractorValor, Comparator<K> cmp){
        if (array == null) return null;
        if (cmp == null) throw new IllegalArgumentException("Comparador no puede ser null");
        if (extractorValor == null) throw new IllegalArgumentException("La función de extracción de valor no puede ser null");

        int count = 0;
        for (T elemento : array){ if (cmp.compare(valorBuscar,extractorValor.apply(elemento)) == 0) count++;}
        T[] retorno = Arrays.copyOf(array,count);
        int i = 0;
        for (T elemento : array) {
            if (cmp.compare(valorBuscar,extractorValor.apply(elemento)) == 0){
                retorno[i] = elemento;
                i++;
            }
        }
        return retorno;
    }

}
