package Day27;

import java.util.ArrayList;
import java.util.List;

public class Lambda02 {
    public static void main(String[] args) {



        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(4);
        list.add(4);
        list.add(5);
        list.add(5);

        /*

                Example 2: Create a method that prints all values in a list,
                without repeating.
                (Functional)

                // .distinct()
         */
        printWithoutDuplicates(list);

        /*

                Example 3: Create a method that prints the cubes
                of odd numbers in a list of integers, by eliminating
                duplicate values.

                .distinct
                .filter
                .map
                .forEach

         */
        printCubesWithoutDuplicates(list);

    }

    // Example 2
    public static void printWithoutDuplicates(List<Integer> list) {

        list.stream() // 1, 2, 3, 4, 4, 4, 5, 5
                .distinct() // 1, 2, 3, 4, 5
                .forEach(t -> System.out.print(t+" "));

        System.out.println();

    }

    // Example 3
    public static void printCubesWithoutDuplicates(List<Integer> list) {

        list.stream() // 1, 2, 3, 4, 4, 4, 5, 5
                .distinct() // 1, 2, 3, 4, 5
                .filter(t-> t%2!=0) // 1, 3, 5
                .map(t -> t*t*t) // 1, 27, 125
                .forEach(t -> System.out.print(t+" "));

        System.out.println();

    }

}
