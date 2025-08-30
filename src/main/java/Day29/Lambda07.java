package Day29;

import java.util.stream.IntStream;

public class Lambda07 {
    public static void main(String[] args) {

        // Write the code that returns the sum of all integers from 7 to 70
        int sum =0;
        for(int i =7 ; i<=70; i++) {
            sum = sum + i;
        }
        System.out.println(sum);

        int result = getSumOfIntegers();
        System.out.println(result);


        // Create a method that multiplies all integers from 3 to 9.
        int mul = 1;
        for (int j = 3; j <= 9; j++) {
            mul = mul * j; // mul *= j;
        }
        System.out.println(mul);

        int result2 = getMulOfIntegers();
        System.out.println(result2);

    }

    public static int getSumOfIntegers(){

        /*

                .range(7, 70) - 7 is, but 70 isn't included
                .rangeClosed(7,70) - Both 7 and 70 are included

         */
        return IntStream
                .rangeClosed(7,70)
                .reduce(Math::addExact) // Returns OptionalInt
                .getAsInt(); // Integer
                // .reduce(Integer::sum)
                // .reduce(0, (a,b) -> a+b)
    }

    public static int getMulOfIntegers(){

        return IntStream
                .rangeClosed(3, 9)
                .reduce(Math::multiplyExact) // OptionalInt
                .getAsInt(); // Integer

    }



}
