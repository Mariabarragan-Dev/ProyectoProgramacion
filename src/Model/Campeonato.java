package Model;


public class Campeonato {
    private Carrera[] carreras;
    private Coche[] coches;
    private int carreraActual;

    public Campeonato(int numeroCarreras, Coche[] coches) {
        this.carreras = new Carrera[numeroCarreras];
        this.coches = coches;
        this.carreraActual = 0;
    }

    public Carrera[] getCarreras() {
        return carreras;
    }

    public Coche[] getCoches() {
        return coches;
    }

    public int getCarreraActual() {
        return carreraActual;
    }

    public int getNumeroTotalCarreras() {
        return carreras.length;
    }

    public void agregarCarrera(Carrera carrera) {
        if (carreraActual < carreras.length) {
            carreras[carreraActual] = carrera;
            carreraActual++;
        }
    }

    public boolean haTerminado() {
        return carreraActual >= carreras.length;
    }

    public Coche[] getClasificacionGeneral() {
        Coche[] clasificacion = new Coche[coches.length];

        for (int i = 0; i < coches.length; i++) {
            clasificacion[i] = coches[i];
        }

        for (int i = 0; i < clasificacion.length - 1; i++) {
            for (int j = 0; j < clasificacion.length - i - 1; j++) {
                if (clasificacion[j].getPuntosTotal() < clasificacion[j + 1].getPuntosTotal()) {
                    Coche temp = clasificacion[j];
                    clasificacion[j] = clasificacion[j + 1];
                    clasificacion[j + 1] = temp;
                }
            }
        }

        return clasificacion;
    }
}