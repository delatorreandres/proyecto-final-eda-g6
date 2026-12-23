package test;

import algoritmos.busqueda.BusquedaBinaria;
import org.junit.jupiter.api.Test;
import usuarios.Estudiante;
import usuarios.Persona;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BusquedaBinariaTest {

    private Estudiante crearEstudianteValido(String ci) {
        return new Estudiante(ci, "Ana", "Pérez", LocalDate.of(2000,1,1),
                "ana@uni.edu", "1234567", true,
                "Sistemas", 5, false, false);
    }

    @Test
    void busquedaBinariaIdVarios(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona[] arr = {est1,est2,est3};
        est1.setId(1);
        est2.setId(2);
        est3.setId(3);
        assertEquals(est1, BusquedaBinaria.busquedaBinaria(1,arr,Persona::getId));
        assertEquals(est2, BusquedaBinaria.busquedaBinaria(2,arr,Persona::getId));
        assertEquals(est3, BusquedaBinaria.busquedaBinaria(3,arr,Persona::getId));
    }

    @Test
    void busquedaBinariaIdNoMatch(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona[] arr = {est1,est2,est3};
        est1.setId(1);
        est2.setId(3);
        est3.setId(4);
        assertNull(BusquedaBinaria.busquedaBinaria(-2,arr,Persona::getId));
        assertNull(BusquedaBinaria.busquedaBinaria(2,arr, Persona::getId));
        assertNull(BusquedaBinaria.busquedaBinaria(5,arr, Persona::getId));
    }

    @Test
    void busquedaBinariaIdNoArray(){
        assertNull(BusquedaBinaria.busquedaBinaria(1,null,Persona::getId));
    }

    @Test
    void busquedaBinariaCiVarios(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567891");
        Persona est3 = crearEstudianteValido("1234567892");
        Persona[] arr = {est1,est2,est3};
        assertEquals(est1, BusquedaBinaria.busquedaBinaria("1234567890",arr, Persona::getCi));
        assertEquals(est2, BusquedaBinaria.busquedaBinaria("1234567891",arr, Persona::getCi));
        assertEquals(est3, BusquedaBinaria.busquedaBinaria("1234567892",arr, Persona::getCi));
    }

    @Test
    void busquedaBinariaCiNoMatch(){
        Persona est1 = crearEstudianteValido("1234567890");
        Persona est2 = crearEstudianteValido("1234567893");
        Persona est3 = crearEstudianteValido("1234567894");
        Persona[] arr = {est1,est2,est3};
        assertNull(BusquedaBinaria.busquedaBinaria("1234567880",arr, Persona::getCi));
        assertNull(BusquedaBinaria.busquedaBinaria("1234567892",arr, Persona::getCi));
        assertNull(BusquedaBinaria.busquedaBinaria("1234567899",arr, Persona::getCi));
    }

    @Test
    void busquedaBinariaCiNoArray(){
        assertNull(BusquedaBinaria.busquedaBinaria("1234567890",null, Persona::getCi));
    }
}