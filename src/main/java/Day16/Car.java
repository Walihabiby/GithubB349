package Day16;

public class Car {

    /*

            Creating a class

                1. Variables/Fields
                2. Constructors
                3. Methods


                1. Variables / Fields
                    - You are able to declare class-level variables, which are also called
                    fields.

                2. Constructors
                    - You are able to declare either an empty or parameterized constructor
                    depending on your needs.
                    - You can have several constructors.

                3. Methods
                    - You are able to declare methods.

     */

    // Variables / Fields
    String brand = "name";

    String model = "MX5";

    int year = 1990;

    boolean hybrid = false;


    // Constructor
    /*

            - If you won't declare any constructors, an empty constructor will
            be used by Java by default.

            - If you declare a parameterized constructor,

     */
    public Car(){

    }

    public Car(String brand, String model, int year, boolean hybrid){
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.hybrid = hybrid;
    }


    public void move(){
        System.out.println(brand+" is moving!");
    }

    public void stop(){
        System.out.println(brand+" is stopped!");
    }


    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", hybrid=" + hybrid +
                '}';
    }
}










