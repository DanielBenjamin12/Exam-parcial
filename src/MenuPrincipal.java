import java.util.Scanner;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();


        // =========================
        // DATOS DE PRUEBA (MOCK DATA)
        // =========================

        // Libros
        biblioteca.agregarLibro(
                new Libro(
                        "Clean Code",
                        "Robert C. Martin",
                        "9780132350884",
                        5));

        biblioteca.agregarLibro(
                new Libro(
                        "Effective Java",
                        "Joshua Bloch",
                        "9780134685991",
                        3));

        biblioteca.agregarLibro(
                new Libro(
                        "Design Patterns",
                        "Erich Gamma",
                        "9780201633610",
                        2));

        biblioteca.agregarLibro(
                new Libro(
                        "Head First Java",
                        "Kathy Sierra",
                        "9780596009205",
                        4));

        biblioteca.agregarLibro(
                new Libro(
                        "Java: How to Program",
                        "Paul Deitel",
                        "9780134743356",
                        6));


// Usuarios
        biblioteca.agregarUsuario(
                new Usuario(
                        "Daniel De Los Santos",
                        "U001"));

        biblioteca.agregarUsuario(
                new Usuario(
                        "Maria Rodriguez",
                        "U002"));

        biblioteca.agregarUsuario(
                new Usuario(
                        "Carlos Perez",
                        "U003"));

        biblioteca.agregarUsuario(
                new Usuario(
                        "Ana Martinez",
                        "U004"));

        biblioteca.agregarUsuario(
                new Usuario(
                        "Luis Fernandez",
                        "U005"));


// Prestamos de ejemplo
        biblioteca.realizarPrestamo(
                "9780132350884",
                "U001",
                "01/07/2026");

        biblioteca.realizarPrestamo(
                "9780134685991",
                "U002",
                "30/06/2026");

        int opcion;

        do {
            System.out.println("\n===== BIBLIOTECA DIGITAL =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Realizar préstamo");
            System.out.println("4. Devolver libro");
            System.out.println("5. Listar libros");
            System.out.println("6. Listar usuarios");
            System.out.println("7. Listar préstamos");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Copias disponibles: ");
                    int copias = scanner.nextInt();
                    scanner.nextLine();

                    biblioteca.agregarLibro(
                            new Libro(titulo, autor, isbn, copias));

                    System.out.println("Libro registrado correctamente.");
                    break;

                case 2:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("ID Usuario: ");
                    String id = scanner.nextLine();

                    biblioteca.agregarUsuario(
                            new Usuario(nombre, id));

                    System.out.println("Usuario registrado correctamente.");
                    break;

                case 3:
                    System.out.print("ISBN del libro: ");
                    String isbnPrestamo = scanner.nextLine();

                    System.out.print("ID del usuario: ");
                    String idPrestamo = scanner.nextLine();

                    System.out.print("Fecha préstamo: ");
                    String fechaPrestamo = scanner.nextLine();

                    if (biblioteca.realizarPrestamo(
                            isbnPrestamo,
                            idPrestamo,
                            fechaPrestamo)) {

                        System.out.println("Préstamo realizado.");
                    } else {
                        System.out.println("No fue posible realizar el préstamo.");
                    }

                    break;

                case 4:
                    System.out.print("ISBN del libro: ");
                    String isbnDev = scanner.nextLine();

                    System.out.print("ID del usuario: ");
                    String idDev = scanner.nextLine();

                    System.out.print("Fecha devolución: ");
                    String fechaDev = scanner.nextLine();

                    if (biblioteca.realizarDevolucion(
                            isbnDev,
                            idDev,
                            fechaDev)) {

                        System.out.println("Libro devuelto correctamente.");
                    } else {
                        System.out.println("No se encontró el préstamo.");
                    }

                    break;

                case 5:
                    biblioteca.listarLibrosDisponibles();
                    break;

                case 6:
                    biblioteca.listarUsuarios();
                    break;

                case 7:
                    biblioteca.listarPrestamos();
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}