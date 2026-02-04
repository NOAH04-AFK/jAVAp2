public class Motor {
    private double cilindraje;
    private TipoMotor tipoMotor;

    public Motor() {
    }
    public Motor(TipoMotor tipoMotor, double cilindraje) {
        this.tipoMotor = tipoMotor;
        this.cilindraje = cilindraje;
    }

    public double getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(double cilindraje) {
        this.cilindraje = cilindraje;
    }

    public TipoMotor getTipoMotor() {
        return tipoMotor;
    }

    public void setTipoMotor(TipoMotor tipoMotor) {
        this.tipoMotor = tipoMotor;
    }
}
