package algoritmos.ordenamiento;

import java.util.Comparator;
import java.util.Objects;

public class Ordenamiento {

    public static <T> void bubbleSort (T[] arr, Comparator<T> cmp){
        Objects.requireNonNull(cmp, "Comparator no puede ser null");
        if (arr == null || arr.length < 2) return;
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-i-1; j++) {
                //personas.id[j] > personas.id[j+1]
                if (cmp.compare(arr[j], arr[j+1])>0){
                    T p = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = p;
                }
            }
        }
    }

    public static <T> void insertSort (T[] arr, Comparator<T> cmp){
        Objects.requireNonNull(cmp, "Comparator no puede ser null");
        if (arr == null || arr.length < 2) return;
        for (int i = 1; i < arr.length; i++) {
            T key = arr[i];
            int j = i - 1;
            //personas[j].getId() > key.getId()
            while (j >= 0 && cmp.compare(arr[j],key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static <T> void merge (T[] arr, int l, int m, int r, Comparator<T> cmp){
        int n1 = m - l + 1;
        int n2 = r - m;

        T[] L = (T[]) new Object[n1];
        T[] R = (T[]) new Object[n2];

        for (int i = 0; i < n1; i++){
            L[i] = arr[l + i];
        }

        for (int j = 0; j < n2; j++){
            R[j] = arr[m + 1 + j];
        }

        int i = 0, j = 0;

        int k = l;
        while (i < n1 && j < n2) {
            //L[i].getId() <= R[j].getId()
            if (cmp.compare(L[i],R[j]) <= 0) {
                arr[k] = L[i];
                i++;
            }
            else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    private static <T> void mergeSort(T[] arr, int l, int r, Comparator<T> cmp){
        if (l < r) {

            int m = l + (r - l) / 2;

            mergeSort(arr, l, m,cmp);
            mergeSort(arr, m + 1, r,cmp);

            merge(arr, l, m, r,cmp);
        }
    }

    public static <T> void mergeSort(T[] arr, Comparator<T> cmp) {
        Objects.requireNonNull(cmp, "Comparator no puede ser null");
        if (arr == null || arr.length < 2) return;
        int l = 0;
        int r = arr.length-1;
        mergeSort(arr,l,r, cmp);
    }
}
