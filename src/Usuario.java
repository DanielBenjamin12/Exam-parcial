public class Usuario {

    private String nombre;
    private String idUsuario;
    private boolean tieneLibroPrestado;

    public Usuario(String nombre, String idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        this.tieneLibroPrestado = false;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public boolean isTieneLibroPrestado() {
        return tieneLibroPrestado;
    }

    public void setTieneLibroPrestado(boolean tieneLibroPrestado) {
        this.tieneLibroPrestado = tieneLibroPrestado;
    }

    public void mostrarDetalles() {
        System.out.println("  ");
        System.out.println("--------------------------");
        System.out.println("Informacion acerca del usuario:");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + idUsuario);
        System.out.println("Tiene libro prestado: " +
                (tieneLibroPrestado ? "Sí" : "No"));
        System.out.println("--------------------------");
    }
}