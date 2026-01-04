import Model.Coche;
import Model.Campeonato;
import Controller.CampeonatoController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Simulador de carreras de coches");


        int numeroCoches = 0;
        do {
            System.out.print("¿Cuántos coches participarán? (mínimo 2): ");
            numeroCoches = scanner.nextInt();
            scanner.nextLine();

            if (numeroCoches < 2) {
                System.out.println(" Debe haber al menos 2 coches.\n");
            }
        } while (numeroCoches < 2);

        Coche[] coches = new Coche[numeroCoches];

        System.out.println("\n Registro de coches\n");

        for (int i = 0; i < numeroCoches; i++) {
            System.out.println("Coche " + (i + 1) + ":");

            System.out.print("  Marca: ");
            String marca = scanner.nextLine();

            System.out.print("  Modelo: ");
            String modelo = scanner.nextLine();

            int dorsal = i + 1;

            coches[i] = new Coche(marca, modelo, dorsal);

            System.out.println(" Coche registrado con dorsal " + dorsal + "\n");
        }

        int numeroCarreras = 0;
        do {
            System.out.print("¿Cuántas carreras tendrá el campeonato? (mínimo 1): ");
            numeroCarreras = scanner.nextInt();
            scanner.nextLine();

            if (numeroCarreras < 1) {
                System.out.println(" Debe haber al menos 1 carrera.\n");
            }
        } while (numeroCarreras < 1);

        int[] kmCarreras = new int[numeroCarreras];

        System.out.println("\nConfiguración de carreras\n");

        for (int i = 0; i < numeroCarreras; i++) {
            int km = 0;
            do {
                System.out.print("Km de la carrera " + (i + 1) + " (mínimo 100): ");
                km = scanner.nextInt();
                scanner.nextLine();

                if (km < 100) {
                    System.out.println(" La carrera debe tener al menos 100 km.\n");
                }
            } while (km < 100);

            kmCarreras[i] = km;
        }

        Campeonato campeonato = new Campeonato(numeroCarreras, coches);
        CampeonatoController controller = new CampeonatoController();


        System.out.println("Iniciando campeonato");


        for (int i = 0; i < numeroCarreras; i++) {
            controller.ejecutarCarrera(campeonato, kmCarreras[i]);

            if (i < numeroCarreras - 1) {
                System.out.println("\nClasificación provisional");
                controller.mostrarClasificacionGeneral(campeonato);

                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }

        controller.mostrarResumenFinal(campeonato);
        controller.mostrarMatrizResultados(campeonato);

        scanner.close();

        System.out.println("¡Gracias por usar el simulador! \n");
    }
}