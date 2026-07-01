public class Libro {

    private String titulo;
    private String autor;
    private String isbn;
    private int copiasDisponibles;

    public Libro(String titulo, String autor, String isbn, int copiasDisponibles) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.copiasDisponibles = copiasDisponibles;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }

    public void setCopiasDisponibles(int copiasDisponibles) {
        this.copiasDisponibles = copiasDisponibles;
    }

    public void mostrarDetalles() {
        System.out.println("  ");
        System.out.println("--------------------------");
        System.out.println("Informacion acerca del libro:");
        System.out.println("Titulo: " + titulo + ", Autor: " + autor + ", ISBN: " + isbn + ", Copias disponibles: " + copiasDisponibles);
        System.out.println("--------------------------");
    }
}