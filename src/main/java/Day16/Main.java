package Day16;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Scanner: Data Type (Class Name)
        // sc: Variable name
        // new Scanner(): Constructor, to initialize the object
        // System.in: a Parameter
        Scanner sc = new Scanner(System.in);


        Car car = new Car();
        System.out.println(car.brand);


        Car car1 = new Car("Mercedes", "A200", 2014, false);
        System.out.println(car1.brand);
        car1.move();
        car1.stop();


        car.move();
        car.stop();


        System.out.println(car1);


        Car car2 = new Car("ABC", "123", 2004, true);
        car2.move();

        /*

                User:
                    - username
                    - password
                    - email
                    - birthdate


         */









    }
}
