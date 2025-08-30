package Day21;

public class Main {
    public static void main(String[] args) {

        Civic civic = new Civic();
        civic.engine();
        civic.music();

        System.out.println(civic.price);
        // civic.price = 50; // You cannot assign new values to a final variable.

        Accord accord = new Accord();
        accord.engine();
        accord.music();

        System.out.println("--------------------------------------");
        // Interfaces

        AudiA4 car1 = new AudiA4();
        car1.turbo();
        car1.digital();
        car1.run();
        car1.speed();

        // Engine engine = new

        // Engine.price = 124124; // Since it's a final variable, you cannot change it.
        System.out.println(Engine.price);
        System.out.println(Brake.price);
        System.out.println(AC.price);

        Engine.power();

    }
}
