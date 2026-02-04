public enum TipoAutomovil {
    SEDAN("Sedan","Auto Normal",4),
    STATION_WAGON("Station Wagon","Auto Grande",5),
    HATCHBACK("Hatchback","Auto Compacto",4),
    PICKUP("Pickup","Camioneta",5),
    COUPE("Coupe","Auto Pequeño",4),
    CONVERTIBLE("Convertible","Auto Deportivo",2),
    FURGON("Furgon","Auto Utilitario",4);



    private final String nombre;
    private final int numerodePuertas;
    private final String descripcionn;


    TipoAutomovil(String nombre, String descripcionn, int numerodePuertas) {
        this.nombre = nombre;
        this.descripcionn = descripcionn;
        this.numerodePuertas = numerodePuertas;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumerodePuertas() {
        return numerodePuertas;
    }

    public String getDescripcionn() {
        return descripcionn;
    }
}
