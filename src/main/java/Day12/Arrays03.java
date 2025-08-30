package Day12;

import java.util.Arrays;

public class Arrays03 {
    public static void main(String[] args) {

        /*
            Example 1: Create an Array of type int called ages and place 6 elements in it,
            display the sum of the smallest and the largest of these elements
         */
        // [15, 30, 45, 25, 20] // 15 + 45 = 60
        int[] ages = {100, 30, 45, 25, 20};
        int min = ages[0];
        int max = ages[0];

        // 1
        for (int i=0; i<ages.length; i++){

            // Minimum
            if (ages[i] < min)
                min = ages[i];

            // Maximum
            if (ages[i] > max)
                max = ages[i];

        }
        System.out.println(min);
        System.out.println(max);
        System.out.println("Sum: "+ (min+max));

        // 2
        for (int i=0; i<ages.length; i++){

            // Minimum
            min = Math.min(min, ages[i]);

            // Maximum
            max = Math.max(max, ages[i]);

        }
        System.out.println(min);
        System.out.println(max);
        System.out.println("Sum: "+ (min+max));


        System.out.println("---------------------------------------------");
        // 3
        System.out.println("Array before: "+ Arrays.toString(ages));
        Arrays.sort(ages); // [20, 25, 30, 45, 100]
        System.out.println("Array after: "+ Arrays.toString(ages));
        System.out.println(ages[0]+ ages[ages.length-1]);


        // Example 2: Create an int array and write the elements less that are than 5 using For-Each Loop.
        int[] numbers = {12, 3, -3, 4, 6, 10};
        for (int i=0; i<numbers.length; i++){
            int number = numbers[i];

            if(number<5)
                System.out.println(number);
        }

        for (int a : numbers){
            if (a<5)
                System.out.println(a);
        }


    }
}
