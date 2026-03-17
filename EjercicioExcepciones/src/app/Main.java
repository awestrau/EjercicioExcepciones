package app;

import excepciones.*;
import modelos.*;
import servicios.*;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        
        // 1. Crear la biblioteca (ya hecho)
        // 2. Registrar varios materiales
        biblioteca.registrarMaterial(new Libro("L001", "El Quijote", "Miguel de Cervantes", "123-456"));
        biblioteca.registrarMaterial(new Libro("L002", "Cien Años de Soledad", "Gabriel García Márquez", "789-012"));
        biblioteca.registrarMaterial(new Revista("R001", "National Geographic", 100));
        biblioteca.registrarMaterial(new Revista("R002", "Time", 202));
        biblioteca.registrarMaterial(new Libro("L003", "1984", "George Orwell", "333-444"));
        
        // 3. Registrar varios usuarios
        biblioteca.registrarUsuario(new Usuario(1, "Alice"));
        biblioteca.registrarUsuario(new Usuario(2, "Bob"));

        System.out.println("=== 1. Préstamo exitoso ===");
        try {
            biblioteca.prestarMaterial(1, "L001");
            System.out.println("Préstamo de L001 al usuario 1 exitoso.");
        } catch (BibliotecaException e) {
            System.out.println("Error: " + e.getMessage());
            RegistroErrores.registrar(e);
        } finally {
            System.out.println("Operación 1 finalizada.\n");
        }

        System.out.println("=== 2. Intentar prestar un material ya prestado ===");
        try {
            biblioteca.prestarMaterial(2, "L001");
            System.out.println("Préstamo de L001 al usuario 2 exitoso.");
        } catch (BibliotecaException e) {
            System.out.println("Error: " + e.getMessage());
            RegistroErrores.registrar(e);
        } finally {
            System.out.println("Operación 2 finalizada.\n");
        }

        System.out.println("=== 3. Intentar prestar un material inexistente ===");
        try {
            biblioteca.prestarMaterial(1, "L999");
            System.out.println("Préstamo de L999 al usuario 1 exitoso.");
        } catch (BibliotecaException e) {
            System.out.println("Error: " + e.getMessage());
            RegistroErrores.registrar(e);
        } finally {
            System.out.println("Operación 3 finalizada.\n");
        }

        System.out.println("=== 4. Intentar prestar con usuario inexistente ===");
        try {
            biblioteca.prestarMaterial(99, "R001");
            System.out.println("Préstamo de R001 al usuario 99 exitoso.");
        } catch (BibliotecaException e) {
            System.out.println("Error: " + e.getMessage());
            RegistroErrores.registrar(e);
        } finally {
            System.out.println("Operación 4 finalizada.\n");
        }

        System.out.println("=== 5. Superar el máximo de préstamos permitidos ===");
        try {
            biblioteca.prestarMaterial(1, "L002");
            System.out.println("Préstamo de L002 al usuario 1 exitoso.");
            biblioteca.prestarMaterial(1, "R001");
            System.out.println("Préstamo de R001 al usuario 1 exitoso.");
            biblioteca.prestarMaterial(1, "R002"); // Excede el máximo
            System.out.println("Préstamo de R002 al usuario 1 exitoso.");
        } catch (BibliotecaException e) {
            System.out.println("Error: " + e.getMessage());
            RegistroErrores.registrar(e);
        } finally {
            System.out.println("Operación 5 finalizada.\n");
        }
    }
}
