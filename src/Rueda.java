public class Rueda {
    private String fafricante;
    private int aro;
    private double ancho;

    public Rueda(String fafricante, double ancho, int aro) {
        this.fafricante = fafricante;
        this.ancho = ancho;
        this.aro = aro;
    }


    public String getFafricante() {
        return fafricante;
    }

    public int getAro() {
        return aro;
    }

    public double getAncho() {
        return ancho;
    }
}
