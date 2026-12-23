package test;

import algoritmos.busqueda.BusquedaLineal;
import org.junit.jupiter.api.Test;
import usuarios.Estudiante;
import usuarios.Persona;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BusquedaLinealTest {

    private Estudiante crearEstudianteValido(String ci) {
        return new Estudiante(ci, "Ana", "Pérez", LocalDate.of(2000,1,1),
                "ana@uni.edu", "1234567", true,
                "Sistemas", 5, false, false);
    }


    @Test
    void busquedaLinealIdUno() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        arr[0].setId(1);
        assertEquals(arr[0], BusquedaLineal.busquedaLineal(1,arr,Persona::getId));
    }

    @Test
    void busquedaLinealIdVarios() {
        Persona[] arr = new Persona[3];
        arr[0] = crearEstudianteValido("1234567890");
        arr[1] = crearEstudianteValido("1234567891");
        arr[2] = crearEstudianteValido("1234567892");
        arr[0].setId(1);
        arr[1].setId(2);
        arr[2].setId(3);
        assertEquals(arr[0], BusquedaLineal.busquedaLineal(1,arr,Persona::getId));
        assertEquals(arr[1], BusquedaLineal.busquedaLineal(2,arr,Persona::getId));
        assertEquals(arr[2], BusquedaLineal.busquedaLineal(3,arr,Persona::getId));
    }

    @Test
    void busquedaLinealIdNoMatch() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        arr[0].setId(1);
        assertNull(BusquedaLineal.busquedaLineal(2,arr,Persona::getId));
    }

    @Test
    void busquedaLinealIdNoArray() {
        assertNull(BusquedaLineal.busquedaLineal(1,null,Persona::getId));
    }

    @Test
    void busquedaLinealCiUno() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(arr[0], BusquedaLineal.busquedaLineal("1234567890",arr,Persona::getCi));
    }

    @Test
    void busquedaLinealCiVarios() {
        Persona[] arr = new Persona[3];
        arr[0] = crearEstudianteValido("1234567890");
        arr[1] = crearEstudianteValido("1234567891");
        arr[2] = crearEstudianteValido("1234567892");
        assertEquals(arr[0], BusquedaLineal.busquedaLineal("1234567890",arr,Persona::getCi));
        assertEquals(arr[1], BusquedaLineal.busquedaLineal("1234567891",arr,Persona::getCi));
        assertEquals(arr[2], BusquedaLineal.busquedaLineal("1234567892",arr,Persona::getCi));
    }

    @Test
    void busquedaLinealCiNoMatch() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertNull(BusquedaLineal.busquedaLineal("1234567899",arr,Persona::getCi));
    }

    @Test
    void busquedaLinealCiNoArray() {
        assertNull(BusquedaLineal.busquedaLineal("1234567890",null,Persona::getCi));
    }

    @Test
    void busquedaLinealNombresUno() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(1, BusquedaLineal.busquedaLinealMulti("Ana",arr,Persona::getNombres,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealNombresVarios() {
        Persona[] arr = new Persona[3];
        arr[0] = crearEstudianteValido("1234567890");
        arr[1] = crearEstudianteValido("1234567891");
        arr[2] = crearEstudianteValido("1234567892");
        assertEquals(3, BusquedaLineal.busquedaLinealMulti("Ana",arr,Persona::getNombres,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealNombresNoMatch() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(0, BusquedaLineal.busquedaLinealMulti("AAAAAA", arr,Persona::getNombres,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealNombresNoArray() {
        assertNull(BusquedaLineal.busquedaLinealMulti("AAAAAA", null,Persona::getNombres,String.CASE_INSENSITIVE_ORDER));
    }

    @Test
    void busquedaLinealNombresIgnoreCase() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(arr[0], BusquedaLineal.busquedaLinealMulti("ana", arr,Persona::getNombres,String.CASE_INSENSITIVE_ORDER)[0]);
    }

    @Test
    void busquedaLinealApellidosUno() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(1, BusquedaLineal.busquedaLinealMulti("Pérez",arr,Persona::getApellidos,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealApellidosVarios() {
        Persona[] arr = new Persona[3];
        arr[0] = crearEstudianteValido("1234567890");
        arr[1] = crearEstudianteValido("1234567891");
        arr[2] = crearEstudianteValido("1234567892");
        assertEquals(3, BusquedaLineal.busquedaLinealMulti("Pérez",arr,Persona::getApellidos,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealApellidosNoMatch() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(0, BusquedaLineal.busquedaLinealMulti("AAAAAA", arr,Persona::getApellidos,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealApellidosNoArray() {
        assertNull(BusquedaLineal.busquedaLinealMulti("AAAAAA", null,Persona::getApellidos,String.CASE_INSENSITIVE_ORDER));
    }

    @Test
    void busquedaLinealApellidosIgnoreCase() {
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertEquals(1, BusquedaLineal.busquedaLinealMulti("pérez",arr,Persona::getApellidos,String.CASE_INSENSITIVE_ORDER).length);
    }

    @Test
    void busquedaLinealApellidosNoExtractFunction(){
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertThrows(IllegalArgumentException.class,()->BusquedaLineal.busquedaLinealMulti("AAAAAA", arr,null,String.CASE_INSENSITIVE_ORDER));
    }

    @Test
    void busquedaLinealApellidosNoComparator(){
        Persona[] arr = new Persona[1];
        arr[0] = crearEstudianteValido("1234567890");
        assertThrows(IllegalArgumentException.class,()->BusquedaLineal.busquedaLinealMulti("AAAAAA", arr,Persona::getApellidos,null));
    }
}