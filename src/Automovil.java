public class Automovil {

    private int id;
    private String fabricante;
    private String modelo;
    private Color color = Color.GRIS;
    private Motor cilindraje;
    private Estanque estanque;
    private Persona Owner;
    private Rueda[] ruedas;
    private int idcR;



    private TipoAutomovil tipoAutomovil;

    private static Color colorpatente = Color.NARANJA;
    private static int capcaidadEstanque = 100;
    private static int ultimoid;

    public static final Integer VELOCIDAD_MAXIMA_CARRETERA = 120;
    public static final Integer VELOCIDAD_MAXIMA_CIUDAD = 60;


    public Automovil(){
        this.id = ultimoid++;
        this.ruedas = new Rueda[5];
    }

    public Automovil(String fabricante, String modelo){
        this();
        this.fabricante = fabricante;
        this.modelo = modelo;
    }


    public Automovil(String fabricante, String modelo,Color color){
        this(fabricante,modelo);
        this.color = color;
    }

    public Automovil(String fabricante, String modelo,Color color, Motor cilindraje){
        this(fabricante,modelo,color);
        this.cilindraje = cilindraje;
    }

    public Automovil(String fabricante, String modelo, Color color, Motor cilindraje, Estanque estanque) {
        this(fabricante, modelo, color, cilindraje);
        this.estanque = estanque;
    }

    public Automovil(String fabricante, String modelo, Color color, Motor cilindraje, Estanque estanque, Persona owner, Rueda[] ruedas) {
        this(fabricante, modelo, color, cilindraje,estanque);
        this.Owner = owner;
        this.ruedas = ruedas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }


    public TipoAutomovil getTipoAutomovil() {
        return tipoAutomovil;
    }

    public void setTipoAutomovil(TipoAutomovil tipoAutomovil) {
        this.tipoAutomovil = tipoAutomovil;
    }

    public static Color getColorpatente() {
        return colorpatente;
    }

    public static void setColorpatente(Color colorpatente) {
        Automovil.colorpatente = colorpatente;
    }

    public static int getCapcaidadEstanque() {
        return capcaidadEstanque;
    }

    public static void setCapcaidadEstanque(int capcaidadEstanque) {
        Automovil.capcaidadEstanque = capcaidadEstanque;
    }

    public static int getUltimoid() {
        return ultimoid;
    }

    public static void setUltimoid(int ultimoid) {
        Automovil.ultimoid = ultimoid;
    }

    public Motor getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(Motor cilindraje) {
        this.cilindraje = cilindraje;
    }

    public Rueda[] getRuedas() {
        return ruedas;
    }

    public void setRuedas(Rueda[] ruedas) {
        this.ruedas = ruedas;
    }

    public Persona getOwner() {
        return Owner;
    }

    public void setOwner(Persona owner) {
        Owner = owner;
    }

    public Estanque getEstanque() {
        return estanque;
    }

    public void setEstanque(Estanque estanque) {
        this.estanque = estanque;
    }


    public String verdetalle(){
        String detalle = "ID auto =" + this.id +
                "\nFabricante = " + this.fabricante +
                "\nModelo = " + this.modelo;
        if(this.getTipoAutomovil() != null){
            detalle += "\nTipo de automovil = " + this.getTipoAutomovil().getDescripcionn();
        }
                detalle += "\nColor = " + this.color.getColor() +
                "\nColor de patente = " + colorpatente +
                "\nCilindraje = " + this.cilindraje.getCilindraje();
        if (Owner != null){
            detalle += "Nombre del dueño del vehiculo: " + this.getOwner();
        }

        if (getRuedas() != null){
            detalle += "Ruedas del Automovil: ";
            for (Rueda r: this.getRuedas()){
                detalle+= "\n" + r.getFafricante() + ", Aro: " + r.getAro() + ", Ancho: " + r.getAncho();
            }
        }
        return detalle;
    }

    public String acelerar(int rpm){
        return "El auto " + this.fabricante + "acelera a " + rpm + "rpm";
    }

    public String frenar(){
        return "El auto " + this.fabricante + "" + this.modelo + "frenando";
    }


    public String acelerarFrenar (int rpm){
        String acelerar = this.acelerar(rpm);
        String frenar = this.frenar();
        return acelerar + "\n" + frenar;
    }

    public float calcularConsumo(int km, float porcentajeGsolina){
        return km/(this.estanque.getCapacidad() * porcentajeGsolina);
    }

    public float calcularConsumo1(int km, float porcentajeGsolina){
        return km/(this.estanque.getCapacidad() * porcentajeGsolina/100f);
    }

    public static float calcularConsumoEstatico(int km, float porcentajeGsolina){
        return km/(Automovil.capcaidadEstanque * (porcentajeGsolina / 100f));
    }


    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Automovil)){
            return false;
        }
        Automovil auto = (Automovil) obj;
        return (this.fabricante != null && this.modelo != null
                && this.fabricante.equals(auto.fabricante)
                && this.modelo.equals(auto.modelo));
    }



    public void addRueda(Rueda r){
        this.ruedas[idcR++] = r;
    }


}
