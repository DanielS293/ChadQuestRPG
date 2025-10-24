package dominio;

import java.util.ArrayList;
import java.util.List;

public class Jugador {
    private String nombre;
    private int[] puntosPorMision;
    private List<Logro> logros;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntosPorMision = new int[5];
        this.logros = new ArrayList<>();
    }

    public void setPuntajesMision(int numMision, int puntos) {
        this.puntosPorMision[numMision] = puntos;
    }

    public int[] getPuntosPorMision() {
        return puntosPorMision;
    }

    public List<Logro> getLogros() {
        return logros;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarLogro(Logro logro) {
        if (!this.logros.contains(logro)) {
            this.logros.add(logro);
        }
    }

    public int calcularTotal() {
        int total = 0;
        for (int puntos : puntosPorMision) {
            total += puntos;
        }
        return total;
    }
}