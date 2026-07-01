import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> listaLibros;
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<Prestamo> listaPrestamos;

    public Biblioteca() {
        listaLibros = new ArrayList<>();
        listaUsuarios = new ArrayList<>();
        listaPrestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        listaLibros.add(libro);
    }

    public void agregarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public Libro buscarLibroPorISBN(String isbn) {
        for (Libro libro : listaLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public Usuario buscarUsuarioPorID(String idUsuario) {
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getIdUsuario().equals(idUsuario)) {
                return usuario;
            }
        }
        return null;
    }

    public boolean realizarPrestamo(String isbnLibro,
                                    String idUsuario,
                                    String fechaPrestamo) {

        Libro libro = buscarLibroPorISBN(isbnLibro);
        Usuario usuario = buscarUsuarioPorID(idUsuario);

        if (libro == null || usuario == null) {
            return false;
        }

        if (libro.getCopiasDisponibles() <= 0) {
            System.out.println("No hay copias disponibles.");
            return false;
        }

        if (usuario.isTieneLibroPrestado()) {
            System.out.println("El usuario ya tiene un libro prestado.");
            return false;
        }

        libro.setCopiasDisponibles(
                libro.getCopiasDisponibles() - 1);

        usuario.setTieneLibroPrestado(true);

        listaPrestamos.add(
                new Prestamo(libro, usuario, fechaPrestamo));

        return true;
    }

    public boolean realizarDevolucion(String isbnLibro,
                                      String idUsuario,
                                      String fechaDevolucion) {

        for (Prestamo prestamo : listaPrestamos) {

            if (prestamo.getLibroPrestado().getIsbn().equals(isbnLibro)
                    && prestamo.getUsuarioQuePresta().getIdUsuario().equals(idUsuario)
                    && prestamo.getFechaDevolucion() == null) {

                prestamo.getLibroPrestado().setCopiasDisponibles(
                        prestamo.getLibroPrestado().getCopiasDisponibles() + 1);

                prestamo.getUsuarioQuePresta()
                        .setTieneLibroPrestado(false);

                prestamo.setFechaDevolucion(fechaDevolucion);

                return true;
            }
        }

        return false;
    }

    public void listarLibrosDisponibles() {
        for (Libro libro : listaLibros) {
            libro.mostrarDetalles();
        }
    }

    public void listarUsuarios() {
        for (Usuario usuario : listaUsuarios) {
            usuario.mostrarDetalles();
        }
    }

    public void listarPrestamos() {
        for (Prestamo prestamo : listaPrestamos) {
            prestamo.mostrarDetalles();
        }
    }
}