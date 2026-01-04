package Controller;

import Model.Coche;
import Model.Carrera;
import Model.Campeonato;

public class CampeonatoController {
    private CarreraController carreraController;

    public CampeonatoController() {
        this.carreraController = new CarreraController();
    }

    public void ejecutarCarrera(Campeonato campeonato, int kmCarrera) {
        if (campeonato.haTerminado()) {
            System.out.println(" El campeonato ha finalizado.");
            return;
        }

        int numeroCarrera = campeonato.getCarreraActual() + 1;
        Carrera carrera = new Carrera(campeonato.getCoches(), kmCarrera, numeroCarrera);

        carreraController.simularCarrera(carrera);
        Coche[] cochesOrdenados = carreraController.ordenarPorKm(carrera.getCoches());
        carreraController.asignarPuntos(cochesOrdenados);
        carreraController.mostrarPodio(cochesOrdenados);

        campeonato.agregarCarrera(carrera);
    }

    public void mostrarClasificacionGeneral(Campeonato campeonato) {

        System.out.println("Clasificación general del campeonato");


        Coche[] clasificacion = campeonato.getClasificacionGeneral();

        System.out.printf("%-4s %-6s %-30s %s%n", "Pos", "Dorsal", "Piloto", "Puntos");
        System.out.println("═══════════════════════════════════════════════");

        for (int i = 0; i < clasificacion.length; i++) {
            Coche coche = clasificacion[i];

            String emoji = "";
            if (i == 0) emoji = "🥇";
            else if (i == 1) emoji = "🥈";
            else if (i == 2) emoji = "🥉";

            System.out.printf("%-4s %-6d %-30s %d%n",
                    (i + 1) + "º" + emoji,
                    coche.getDorsal(),
                    coche.getMarca() + " " + coche.getModelo(),
                    coche.getPuntosTotal());
        }

        System.out.println("═══════════════════════════════════════════════\n");

        if (clasificacion.length > 0) {
            Coche lider = clasificacion[0];
            System.out.println(" Líder: " + lider + " con " + lider.getPuntosTotal() + " puntos");
        }
    }

    public void mostrarResumenFinal(Campeonato campeonato) {

        System.out.println("Campeonato finalizado");


        System.out.println("Total de carreras disputadas: " + campeonato.getNumeroTotalCarreras());

        mostrarClasificacionGeneral(campeonato);

        Coche[] clasificacion = campeonato.getClasificacionGeneral();
        if (clasificacion.length > 0) {
            Coche ganador = clasificacion[0];

            System.out.println(" Campeón: " + ganador);
            System.out.println(" Puntos totales: " + ganador.getPuntosTotal());

        }
    }

    public void mostrarMatrizResultados(Campeonato campeonato) {

        System.out.println("Matriz de resultados");


        Coche[] coches = campeonato.getCoches();
        Carrera[] carreras = campeonato.getCarreras();

        int[][] matrizPosiciones = new int[coches.length][carreras.length];

        for (int j = 0; j < carreras.length; j++) {
            Coche[] cochesOrdenados = carreraController.ordenarPorKm(carreras[j].getCoches());

            for (int posicion = 0; posicion < cochesOrdenados.length; posicion++) {
                Coche cocheEnPosicion = cochesOrdenados[posicion];

                for (int i = 0; i < coches.length; i++) {
                    if (coches[i].getDorsal() == cocheEnPosicion.getDorsal()) {
                        matrizPosiciones[i][j] = posicion + 1;
                        break;
                    }
                }
            }
        }

        System.out.print("Dorsal | Piloto                | ");
        for (int j = 0; j < carreras.length; j++) {
            System.out.printf("Car %-3d | ", (j + 1));
        }
        System.out.println("Total");

        System.out.print("-------|----------------------|");
        for (int j = 0; j < carreras.length; j++) {
            System.out.print("---------|");
        }
        System.out.println("-------");

        for (int i = 0; i < coches.length; i++) {
            Coche coche = coches[i];

            System.out.printf("  %-5d| ", coche.getDorsal());

            String nombreCoche = coche.getMarca() + " " + coche.getModelo();
            if (nombreCoche.length() > 20) {
                nombreCoche = nombreCoche.substring(0, 17) + "...";
            }
            System.out.printf("%-20s | ", nombreCoche);

            for (int j = 0; j < carreras.length; j++) {
                int posicion = matrizPosiciones[i][j];

                String emoji = "";
                if (posicion == 1) emoji = "🥇";
                else if (posicion == 2) emoji = "🥈";
                else if (posicion == 3) emoji = "🥉";

                System.out.printf("  %-2d %-4s| ", posicion, emoji);
            }

            System.out.printf(" %-5d", coche.getPuntosTotal());
            System.out.println();
        }

        System.out.println("\n💡 Esta matriz muestra la posición obtenida por cada coche en cada carrera");
        System.out.println("   Filas = Coches | Columnas = Carreras | Última columna = Puntos totales\n");
    }
}