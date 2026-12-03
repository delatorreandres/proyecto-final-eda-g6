import java.time.LocalDate;

public class Main {

    //datos de ejemplo
    private static void precarga(ArregloDinamico<Persona> personas){
        personas.insertar(new Estudiante(
                "12345678", "Ana", "Pérez", LocalDate.of(2002, 5, 14),
                "ana@uni.edu", "70000001", true,
                "Ingeniería de Sistemas", 5));

        personas.insertar(new Estudiante(
                "87654321", "Luis", "Gómez", LocalDate.of(2003, 9, 2),
                "luis@uni.edu", "70000002", true,
                "Derecho", 3));

        personas.insertar(new Personal(
                "11223344", "María", "López", LocalDate.of(1985, 1, 20),
                "maria@uni.edu", "70000003", true,
                "Biblioteca", "Bibliotecaria", "08:00-16:00"));

        personas.insertar(new Personal(
                "44332211", "Carlos", "Ruiz", LocalDate.of(1990, 11, 8),
                "carlos@uni.edu", "70000004", true,
                "Soporte Tecnológico", "Técnico", "09:00-17:00"));
    }

    public static void main(String[] args) {

        ArregloDinamico<Persona> personas = new ArregloDinamico<>(2);

        precarga(personas);

        System.out.println("Capacidad inicial tras 4 inserciones: " + personas.getCapacidad());
        System.out.println("Tamaño actual: " + personas.getSize());

        mostrarTodo(personas);

        System.out.println("\nElemento en posición 0:");
        System.out.println(personas.obtener(0));

        System.out.println("\nElemento en posición 10 (fuera de rango):");
        System.out.println(personas.obtener(10));
    }

    public static void mostrarTodo(ArregloDinamico<Persona> personas) {
        System.out.println("\n=== Listado de personas ===");
        for (int i = 0; i < personas.getSize(); i++) {
            System.out.println("[" + i + "] " + personas.obtener(i));
        }
    }
}
