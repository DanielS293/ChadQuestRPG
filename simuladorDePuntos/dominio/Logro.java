package dominio;

public class Logro {
    private String nombre;
    private String descripcion;
    private boolean desbloqueado;

    public Logro(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.desbloqueado = false;
    }


    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }


    public boolean isDesbloqueado() {
        return desbloqueado;
    }


    public void desbloquear() {
        this.desbloqueado = true;
    }


    @Override
    public String toString() {
        return String.format("%-25s: %s (%s)",
                nombre,
                descripcion,
                desbloqueado ? "DESBLOQUEADO" : "BLOQUEADO"
        );
    }
}