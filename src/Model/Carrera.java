package Model;

public class Carrera {
    private Coche[] coches;
    private int kmTotales;
    private int numeroCarrera;

    public Carrera(Coche[] coches, int kmTotales, int numeroCarrera) {
        this.coches = coches;
        this.kmTotales = kmTotales;
        this.numeroCarrera = numeroCarrera;
    }

    public Coche[] getCoches() {
        return coches;
    }

    public int getKmTotales() {
        return kmTotales;
    }

    public int getNumeroCarrera() {
        return numeroCarrera;
    }

    public void reiniciarKmCoches() {
        for (int i = 0; i < coches.length; i++) {
            coches[i].resetearKm();
        }
    }

    public boolean hayGanador() {
        for (int i = 0; i < coches.length; i++) {
            if (coches[i].getKm() >= kmTotales) {
                return true;
            }
        }
        return false;
    }

    public int getCantidadCoches() {
        return coches.length;
    }
}