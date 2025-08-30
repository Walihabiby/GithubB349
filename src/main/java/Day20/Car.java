package Day20;

public class Car {

    private String make = "Mazda";

    private String model = "MX5";

    public static int carCount = 0;

    // Instance Block
    /*

            Anything written inside the Instance Block will
            get executed each time an instance is being initialized.

     */
    {
        System.out.println("Car object created");
        Car.carCount++;
    }

    // Static Block
    /*

            Anything written inside a Static Block will get
            executed only ONCE, while the program is running.
                - It still requires an instance/object to be created
                from that class.

     */
    static {
        System.out.println("Car production started!");
    }


    public static void test(){
        System.out.println("TEST");
    }

}
