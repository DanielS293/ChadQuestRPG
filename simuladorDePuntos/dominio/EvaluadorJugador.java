package dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;

public class EvaluadorJugador {
    private Jugador jugador;
    private List<Logro> logrosDisponibles;

    public EvaluadorJugador(Jugador jugador) {
        this.jugador = jugador;
        this.logrosDisponibles = new ArrayList<>();
        inicializarLogrosDisponibles();
    }

    // Se cargan logros para posteriormente mostrarlos en el resumen.
    public void inicializarLogrosDisponibles() {
        logrosDisponibles.add(new Logro("Chad del RPG", "Superar los 300 puntos totales."));
        logrosDisponibles.add(new Logro("Mini Stone Chad", "Superar 75 puntos en al menos 3 misiones."));
        logrosDisponibles.add(new Logro("Constante", "La diferencia entre misión máxima y mínima es menor a 20."));
        logrosDisponibles.add(new Logro("Piedad del Backend", "Fallar al menos una misión (0 puntos)."));
    }

    // Se evalúa si es un Chad (más de 300 puntos).
    public void evaluarChad(int total) {
        System.out.println("\n=== Evaluación Chad ===");
        if (total > 300) {
            System.out.println("¡Felicidades! Sos un verdadero Chad del RPG");
            desbloquearLogro("Chad del RPG");
        } else {
            System.out.println("Te falta entrenamiento, joven aprendiz...");
        }
    }

    // Se busca misión con el puntaje mas alto.
    public void evaluarMejorMision(int[] puntosPorMision) {
        System.out.println("\n=== Mejor Misión ===");
        int maxPuntos = 0;
        int mejorMision = 0;

        for (int i = 0; i < puntosPorMision.length; i++) {
            if (puntosPorMision[i] > maxPuntos) {
                maxPuntos = puntosPorMision[i];
                mejorMision = i + 1;
            }
        }

        System.out.printf("Tu mejor desempeño fue en la misión %d con %d puntos.\n", mejorMision, maxPuntos);
    }

    // Se verifica si hay alguna misión fallida.
    public void evaluarMisionesFallidas(int[] puntosPorMision) {
        System.out.println("\n=== Misiones Fallidas ===");
        for (int puntos : puntosPorMision) {
            if (puntos == 0) {
                System.out.println("Fallaste al menos una misión. Que el backend te tenga piedad...");
                desbloquearLogro("Piedad del Backend");
                return;
            }
        }
        System.out.println("¡Todas las misiones completadas con éxito!");
    }

    // Se determina si el jugador fue constante (dif. max-min < 20).
    public void evaluarConsistencia(int[] puntosPorMision) {
        System.out.println("\n=== Consistencia ===");
        List<Integer> listaPuntos = new ArrayList<>();
        for (int p : puntosPorMision) {
            listaPuntos.add(p);
        }

        int max = Collections.max(listaPuntos);
        int min = Collections.min(listaPuntos);
        int diferencia = max - min;

        if (diferencia < 20) {
            System.out.printf("¡Ejecución constante! Sos el sueño de un arquitecto de software. (Diferencia: %d puntos)\n", diferencia);
            desbloquearLogro("Constante");
        } else {
            System.out.printf("Se notan picos de rendimiento. (Diferencia: %d puntos)\n", diferencia);
        }
    }

    // Se cuenta cuántas misiones superaron los 75 puntos y evalúa el logro "Mini Stone Chad".
    public void evaluarMisionesDe75Puntos(int[] puntosPorMision) {
        System.out.println("\n=== Misiones de élite (+ 75 puntos) ===");
        int contador = 0;
        for (int puntos : puntosPorMision) {
            if (puntos > 75) {
                contador++;
            }
        }

        if (contador >= 3) {
            System.out.printf("Nivel desbloqueado: Mini Stone Chad! (Misiones con +75 puntos: %d)\n", contador);
            desbloquearLogro("Mini Stone Chad");
        } else {
            System.out.printf("Misiones con +75 puntos: %d. Necesitas más misiones de élite.\n", contador);
        }
    }

    // Se desbloquean logros.
    // Si el logro existe y no está desbloqueado, lo desbloquea y lo agrega al jugador.
    public void desbloquearLogro(String nombreLogro) {
        for (Logro logro : logrosDisponibles) {
            if (logro.getNombre().equals(nombreLogro)) {
                if (!logro.isDesbloqueado()) {
                    logro.desbloquear();
                    Logro logroDesbloqueado = new Logro(logro.getNombre(), logro.getDescripcion());
                    logroDesbloqueado.desbloquear();
                    jugador.agregarLogro(logroDesbloqueado);
                }
                return;
            }
        }
    }

    // Se muestra la tabla de puntuación final con el detalle de cada misión.
    public void mostrarTablaResultados(int[] puntosPorMision, int total) {
        System.out.println("\n====   TABLA DE PUNTUACIÓN FINAL - " + jugador.getNombre().toUpperCase() + "   ====");

        System.out.printf("%-15s | %-10s | %-10s\n", "Misión", "Puntaje", "Acumulado");
        System.out.println("----------------|------------|------------");

        int acumulado = 0;
        for (int i = 0; i < puntosPorMision.length; i++) {
            acumulado += puntosPorMision[i];
            System.out.printf("Misión %-8d | %-10d | %-10d\n", (i + 1), puntosPorMision[i], acumulado);
        }

        System.out.println("----------------|------------|------------");
        System.out.printf("%-15s | %-10s | %-10d\n", "TOTAL FINAL", "", total);
    }

    // Acá se muestra una lista de los logros obtenidos.
    public void mostrarLogros() {
        System.out.println("\n\n====   LOGROS DE " + jugador.getNombre().toUpperCase() + "   ====");

        if (jugador.getLogros().isEmpty()) {
            System.out.println("El jugador no ha desbloqueado ningún logro aún.");
        } else {
            System.out.println("--- Logros Desbloqueados (" + jugador.getLogros().size() + "/" + logrosDisponibles.size() + ") ---");
            for (Logro logro : jugador.getLogros()) {
                System.out.println(logro);
            }
        }

        // Se muestran todos los logros disponibles para contexto, aunque solo se pide los desbloqueados.
        System.out.println("\n--- Logros Disponibles ---");
        for (Logro logro : logrosDisponibles) {
            System.out.println(logro);
        }
    }
}