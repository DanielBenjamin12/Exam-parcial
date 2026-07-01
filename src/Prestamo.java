public class Prestamo {

    private Libro libroPrestado;
    private Usuario usuarioQuePresta;
    private String fechaPrestamo;
    private String fechaDevolucion;

    public Prestamo(Libro libroPrestado, Usuario usuarioQuePresta,
                    String fechaPrestamo) {
        this.libroPrestado = libroPrestado;
        this.usuarioQuePresta = usuarioQuePresta;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = null;
    }

    public Libro getLibroPrestado() {
        return libroPrestado;
    }

    public Usuario getUsuarioQuePresta() {
        return usuarioQuePresta;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public void mostrarDetalles() {
        System.out.println("  ");
        System.out.println("--------------------------");
        System.out.println("Informacion acerca del prestamo:");
        System.out.println("Libro: " + libroPrestado.getTitulo());
        System.out.println("Usuario: " + usuarioQuePresta.getNombre());
        System.out.println("Fecha préstamo: " + fechaPrestamo);
        System.out.println("Fecha devolución: " +
                (fechaDevolucion == null ? "Pendiente" : fechaDevolucion));
        System.out.println("--------------------------");
    }
}