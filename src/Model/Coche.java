package Model;

public class Coche {
    private String marca;
    private String modelo;
    private int dorsal;
    private int km;
    private int puntosTotal;

    public Coche(String marca, String modelo, int dorsal) {
        this.marca = marca;
        this.modelo = modelo;
        this.dorsal = dorsal;
        this.km = 0;
        this.puntosTotal = 0;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getDorsal() {
        return dorsal;
    }

    public int getKm() {
        return km;
    }

    public int getPuntosTotal() {
        return puntosTotal;
    }

    public void setKm(int km) {
        this.km = km;
    }

    public void avanzar(int incremento) {
        this.km += incremento;
    }

    public void sumarPuntos(int puntos) {
        this.puntosTotal += puntos;
    }

    public void resetearKm() {
        this.km = 0;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " (Dorsal: " + dorsal + ")";
    }
}