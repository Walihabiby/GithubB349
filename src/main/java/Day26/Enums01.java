package Day26;

import java.util.Arrays;

public class Enums01 {
    public static void main(String[] args) {

        System.out.println("WARSAW");
        System.out.println("ATHENS");
        System.out.println("ROME");

        System.out.println(Cities.BARCELONA);

        // Getting a city info from user
        String city = "WARSAW";
        if (city.equals(Cities.WARSAW.toString())){
            System.out.println("City is WARSAW!");
        }

        // Cities02
        System.out.println(Cities02.ROME.getPlateCode());

        // to Get all of the cities
        System.out.println(Arrays.toString(Cities02.values()));

        /*

                Let user enter a plate code,
                based on that plate code, find the city name
                and print it out.
                Plate codes cannot be less than 1, and more than 100.

         */

    }
}
