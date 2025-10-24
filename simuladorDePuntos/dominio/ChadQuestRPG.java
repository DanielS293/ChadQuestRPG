package dominio;

import java.util.Arrays;
import java.util.Scanner;

public class ChadQuestRPG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingreso de nombre de jugador.
        System.out.println("=== Bienvenido a ChadQuestRPG ===\n");
        System.out.print("Ingrese su nombre: ");
        Jugador jugador = new Jugador(sc.nextLine());

        // Ingreso de puntos de las misiones.
        System.out.println("Ingrese los puntos de las misiones iniciales:");
        System.out.print("Mision 1: ");
        jugador.setPuntajesMision(0, sc.nextInt());
        System.out.print("Mision 2: ");
        jugador.setPuntajesMision(1, sc.nextInt());
        System.out.print("Mision 3: ");
        jugador.setPuntajesMision(2, sc.nextInt());
        // Puntos predefinidos
        jugador.setPuntajesMision(3, 150);
        jugador.setPuntajesMision(4, 150);
        sc.close();

        // Se calculan puntos acumulados hasta la misión 3.
        int totalHastaMision3 = jugador.getPuntosPorMision()[0] + jugador.getPuntosPorMision()[1] + jugador.getPuntosPorMision()[2];
        System.out.println("\nPuntos acumulados hasta ahora (Misiones 1-3): " + totalHastaMision3);

        // Se calcula el total final con todas las misiones (misiones 1-5).
        int totalFinal = jugador.calcularTotal();
        int[] puntos = jugador.getPuntosPorMision();
        System.out.println("Puntajes por Misión (1-5): " + Arrays.toString(puntos));
        System.out.println("Total de puntos final: " + totalFinal + " pts.");

        // Se evalúan puntos y desbloqueo de Logros.
        EvaluadorJugador evaluador = new EvaluadorJugador(jugador);

        // Se determina si es Chad.
        evaluador.evaluarChad(totalFinal);

        // Se busca la misión con más puntos.
        evaluador.evaluarMejorMision(puntos);

        // Se busca si hay misiones fallidas.
        evaluador.evaluarMisionesFallidas(puntos);

        // Se determina si hubo constancia.
        evaluador.evaluarConsistencia(puntos);

        // Se enumeran misiones con mas de 75 puntos.
        evaluador.evaluarMisionesDe75Puntos(puntos);

        // Se muestra tabla de puntuación.
        evaluador.mostrarTablaResultados(puntos, totalFinal);

        // Se muestran los logros.
        evaluador.mostrarLogros();
    }
}