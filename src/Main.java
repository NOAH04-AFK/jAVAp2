//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Persona Owner1 = new Persona("Pepe","Sierra");

        Automovil mitsubishi = new Automovil("Mitsubishi","Lancer");
        mitsubishi.setCilindraje(new Motor(TipoMotor.GASOLINA,2.0));
        mitsubishi.setEstanque(new Estanque(100));
        mitsubishi.setColor(Color.AZUL);
        mitsubishi.setTipoAutomovil(TipoAutomovil.SEDAN);
        mitsubishi.setOwner(Owner1);
        //mitsubishi.setRuedas(ruedasMit);

        Rueda[] ruedasMit = new Rueda[5];
        for (int i = 0; i < ruedasMit.length; i++){
            mitsubishi.addRueda(new Rueda("Michellin",7.5,16));
        }



        Persona Owner2 = new Persona("Juan","Perez");
        Automovil ferrari = new Automovil("Ferrari","F40");
        ferrari.setCilindraje(new Motor(TipoMotor.GASOLINA,6.0));
        ferrari.setEstanque(new Estanque(100));
        ferrari.setColor(Color.ROJO);
        ferrari.setTipoAutomovil(TipoAutomovil.SEDAN);
        ferrari.setOwner(Owner2);
        //ferrari.setRuedas(ruedasFerrari);
        Rueda[] ruedasFerrari = new Rueda[5];
        for (int i = 0; i < ruedasFerrari.length; i++){
            ferrari.addRueda(new Rueda("Brighstone",3.5,16));
        }

        Persona Owner3 = new Persona("Juan","Segundo");
        Automovil mercedes = new Automovil("Mercedes","AMG G63");
        mercedes.setCilindraje(new Motor(TipoMotor.GASOLINA,3.0));
        mercedes.setEstanque(new Estanque(100));
        mercedes.setColor(Color.GRIS);
        mercedes.setTipoAutomovil(TipoAutomovil.PICKUP);
        mercedes.setOwner(Owner3);
        //mercedes.setRuedas(ruedasMercedes);
        Rueda[] ruedasMercedes = new Rueda[5];
        for (int i = 0; i < ruedasMercedes.length; i++){
            mercedes.addRueda(new Rueda("Brighstone",3.5,16));
        }

        Persona Owner4 = new Persona("Juan","Tercero");
        Automovil ford = new Automovil("Ford","F150 RAPTOR");
        ford.setCilindraje(new Motor(TipoMotor.DISEL,5.0));
        ford.setEstanque(new Estanque(350));
        ford.setColor(Color.AZUL);
        ford.setTipoAutomovil(TipoAutomovil.PICKUP);
        ford.setOwner(Owner4);
        //ford.setRuedas(ruedasFord);
        Rueda[] ruedasFord = new Rueda[5];
        for (int i = 0; i < ruedasFord.length; i++){
           ford.addRueda(new Rueda("Yokohama",10,20));
        }


        System.out.println(mitsubishi.verdetalle());
        System.out.println(ferrari.verdetalle());
        System.out.println(mercedes.verdetalle());
        System.out.println(ford.verdetalle());

        /**System.out.println("Dueño del Vehiculo: " + Owner1 + " Vehiculo: "+mercedes.getModelo());
        for (Rueda r1: mitsubishi.getRuedas()){
            System.out.println(r1.getFafricante() + ", Aro: " + r1.getAro() + ", Ancho:  " + r1.getAncho());
        }*/

        }
    }