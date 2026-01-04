package Controller;

import Model.Coche;
import Model.Carrera;
import java.util.Random;

public class CarreraController {
    private static final Random random = new Random();

    public void simularCarrera(Carrera carrera) {

        System.out.println("Iniciando carrera " + carrera.getNumeroCarrera() + " - " + carrera.getKmTotales() + " km");


        carrera.reiniciarKmCoches();

        int vuelta = 1;

        while (!carrera.hayGanador()) {
            System.out.println("--- Vuelta " + vuelta + " ---");

            Coche[] coches = carrera.getCoches();

            for (Coche coche : coches) {
                int kmAvance = random.nextInt(31) + 20;
                coche.avanzar(kmAvance);
                System.out.println("  " + coche + " avanza " + kmAvance + " km (Total: " + coche.getKm() + " km)");
            }

            vuelta++;

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
        }

        System.out.println("\n¡Carrera terminada!\n");
    }

    public Coche[] ordenarPorKm(Coche[] coches) {
        Coche[] ordenados = new Coche[coches.length];
        for (int i = 0; i < coches.length; i++) {
            ordenados[i] = coches[i];
        }

        for (int i = 0; i < ordenados.length - 1; i++) {
            for (int j = 0; j < ordenados.length - i - 1; j++) {
                if (ordenados[j].getKm() < ordenados[j + 1].getKm()) {
                    Coche temp = ordenados[j];
                    ordenados[j] = ordenados[j + 1];
                    ordenados[j + 1] = temp;
                }
            }
        }

        return ordenados;
    }

    public void asignarPuntos(Coche[] coches) {
        int[] puntosPorPosicion = {10, 8, 6};
        int limite = Math.min(3, coches.length);

        for (int i = 0; i < limite; i++) {
            coches[i].sumarPuntos(puntosPorPosicion[i]);
        }
    }

    public void mostrarPodio(Coche[] coches) {
        System.out.println("\nPodio");
        System.out.println("═══════════════════════════════════════\n");

        String[] medallas = {"🥇", "🥈", "🥉"};
        String[] posiciones = {"1º", "2º", "3º"};

        int limite = Math.min(3, coches.length);

        for (int i = 0; i < limite; i++) {
            System.out.println(medallas[i] + " " + posiciones[i] + " lugar - " + coches[i] + " [" + coches[i].getKm() + " km]");
        }

        System.out.println("═══════════════════════════════════════\n");
    }
}