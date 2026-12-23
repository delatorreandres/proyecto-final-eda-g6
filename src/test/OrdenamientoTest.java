package test;

import algoritmos.ordenamiento.Ordenamiento;
import org.junit.jupiter.api.Test;
import usuarios.Estudiante;
import usuarios.Persona;

import java.time.LocalDate;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class OrdenamientoTest {

    private Estudiante crearEstudianteValido(String ci) {
        return new Estudiante(ci, "Ana", "Pérez", LocalDate.of(2000,1,1),
                "ana@uni.edu", "1234567", true,
                "Sistemas", 5, false, false);
    }

    boolean estaOrdenado(Persona[] arr, Comparator<Persona> cmp){
        for (int i = 0; i < arr.length-1; i++) {
            if (cmp.compare(arr[i],arr[i+1]) > 0) return false;
        }
        return true;
    }

    @Test
    void bubbleArrayVacio(){
        Persona[] arr = new Persona[0];
        Ordenamiento.bubbleSort(arr,Comparator.comparing(Persona::getId));
        assertEquals(0,arr.length);
    }

    @Test
    void bubbleUno(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona[] arr = {est1};
        arr[0].setId(1);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubble2NoSorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona[] arr = {est1,est2};
        arr[0].setId(2);
        arr[1].setId(1);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubble2Sorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona[] arr = {est1,est2};
        arr[0].setId(1);
        arr[1].setId(2);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubble5NoSorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est3,est4,est5,est2};
        arr[0].setId(1);
        arr[1].setId(3);
        arr[2].setId(4);
        arr[3].setId(5);
        arr[4].setId(2);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubble5Sorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(3);
        arr[3].setId(4);
        arr[4].setId(5);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubble5Duplicados(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(2);
        arr[3].setId(3);
        arr[4].setId(1);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubble5Desc(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(5);
        arr[1].setId(4);
        arr[2].setId(3);
        arr[3].setId(2);
        arr[4].setId(1);
        Ordenamiento.bubbleSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void bubbleNoArray(){
        assertDoesNotThrow(()-> Ordenamiento.bubbleSort(null, Comparator.comparing(Persona::getId)));
    }

    @Test
    void insertArrayVacio(){
        Persona[] arr = new Persona[0];
        Ordenamiento.insertSort(arr,Comparator.comparing(Persona::getId));
        assertEquals(0,arr.length);
    }

    @Test
    void insertUno(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona[] arr = {est1};
        arr[0].setId(1);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insert2NoSorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona[] arr = {est1,est2};
        arr[0].setId(2);
        arr[1].setId(1);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insert2Sorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona[] arr = {est1,est2};
        arr[0].setId(1);
        arr[1].setId(2);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insert5NoSorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est3,est4,est5,est2};
        arr[0].setId(1);
        arr[1].setId(3);
        arr[2].setId(4);
        arr[3].setId(5);
        arr[4].setId(2);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insert5Sorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(3);
        arr[3].setId(4);
        arr[4].setId(5);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insert5Duplicados(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(2);
        arr[3].setId(3);
        arr[4].setId(1);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insert5Desc(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(5);
        arr[1].setId(4);
        arr[2].setId(3);
        arr[3].setId(2);
        arr[4].setId(1);
        Ordenamiento.insertSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void insertNoArray(){
        assertDoesNotThrow(()-> Ordenamiento.insertSort(null, Comparator.comparing(Persona::getId)));
    }

    @Test
    void mergeArrayVacio(){
        Persona[] arr = new Persona[0];
        Ordenamiento.mergeSort(arr,Comparator.comparing(Persona::getId));
        assertEquals(0,arr.length);
    }

    @Test
    void mergeUno(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona[] arr = {est1};
        arr[0].setId(1);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void merge2NoSorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona[] arr = {est1,est2};
        arr[0].setId(1);
        arr[1].setId(2);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void merge2Sorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona[] arr = {est1,est2};
        arr[0].setId(1);
        arr[1].setId(2);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void merge5NoSorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est3,est4,est5,est2};
        arr[0].setId(1);
        arr[1].setId(3);
        arr[2].setId(4);
        arr[3].setId(5);
        arr[4].setId(2);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void merge5Sorted(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(3);
        arr[3].setId(4);
        arr[4].setId(5);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void merge5Duplicados(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(2);
        arr[3].setId(3);
        arr[4].setId(1);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void merge5Desc(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3,est4,est5};
        arr[0].setId(5);
        arr[1].setId(4);
        arr[2].setId(3);
        arr[3].setId(2);
        arr[4].setId(1);
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getId));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getId)));
    }

    @Test
    void mergeNoArray(){
        assertDoesNotThrow(()-> Ordenamiento.mergeSort(null, Comparator.comparing(Persona::getId)));
    }

    @Test
    void mergeByCi (){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona est4 = crearEstudianteValido("1234567893");
        Persona est5 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est3,est4,est5,est2};
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getCi));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getCi)));
        assertEquals("1234567890", arr[0].getCi());
        assertEquals("1234567891", arr[1].getCi());
        assertEquals("1234567892", arr[2].getCi());
        assertEquals("1234567893", arr[3].getCi());
        assertEquals("1234567894", arr[4].getCi());
    }

    @Test
    void mergeByNombres (){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        est2.setNombres("bruno");
        Persona est3 = crearEstudianteValido("1234567892");
        est3.setNombres("Carla");
        Persona est4 = crearEstudianteValido("1234567893");
        est4.setNombres("Daniel");
        Persona est5 = crearEstudianteValido("1234567894");
        est5.setNombres("Ernesto");
        Persona[] arr = {est1,est3,est4,est5,est2};
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getNombres,String.CASE_INSENSITIVE_ORDER));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getNombres,String.CASE_INSENSITIVE_ORDER)));
        assertEquals("Ana", arr[0].getNombres());
        assertEquals("bruno", arr[1].getNombres());
        assertEquals("Carla", arr[2].getNombres());
        assertEquals("Daniel", arr[3].getNombres());
        assertEquals("Ernesto", arr[4].getNombres());
    }

    @Test
    void mergeByApellidos (){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        est2.setApellidos("Cabezas");
        Persona est3 = crearEstudianteValido("1234567892");
        est3.setApellidos("Díaz");
        Persona est4 = crearEstudianteValido("1234567893");
        est4.setApellidos("fernández");
        Persona est5 = crearEstudianteValido("1234567894");
        est5.setApellidos("Gutiérrez");
        Persona[] arr = {est1,est3,est4,est5,est2};
        Ordenamiento.mergeSort(arr, Comparator.comparing(Persona::getApellidos,String.CASE_INSENSITIVE_ORDER));
        assertTrue(estaOrdenado(arr,Comparator.comparing(Persona::getApellidos,String.CASE_INSENSITIVE_ORDER)));
        assertEquals("Cabezas", arr[0].getApellidos());
        assertEquals("Díaz", arr[1].getApellidos());
        assertEquals("fernández", arr[2].getApellidos());
        assertEquals("Gutiérrez", arr[3].getApellidos());
        assertEquals("Pérez", arr[4].getApellidos());
    }

    @Test
    void mergeNoComparator (){
        assertThrows(NullPointerException.class,()-> Ordenamiento.mergeSort(new Persona[0],null));
    }
}