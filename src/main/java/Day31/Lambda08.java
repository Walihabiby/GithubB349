package Day31;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Lambda08 {
    public static void main(String[] args) {

        /*

                Function: To create a function inside a method.
                Function<Type, Return Type>:
                    What is the input type? (Type)
                    What is the return type (Return Type)

                .apply(): To execute the function you have created.

         */

        // Square the given number by defining a lambda function
        Function<Integer, Integer> squareValue = x -> {
            int result = x * x;
            return result;
        };

        // 2nd Way
        Function<Integer, Integer> squareValue1 = x -> x * x;

        System.out.println(squareValue.apply(5));

        /*

                What if you need something similar to Functions,
                but you don't want to return anything?

                Consumer!

                .accept(): to provide value to the consumer

         */
        Consumer<Integer> printResult = x -> {
            int squared = x * x;
            System.out.println(squared);
        };
        printResult.accept(5);

        /*

                What if you need something similar to Functions, Consumer,
                but you don't want to get any parameter?

                Supplier!

                <Double>: is the return type

                .get(): to get the result of Supplier.

         */
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println(randomValue.get());


        Predicate<Integer> isEven = x -> x%2 ==0;

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        for (Integer number : numbers) {
            if (isEven.test(number)) {
                System.out.println(number);
            }
        }

        // 2nd Way
        numbers.stream()
                .filter(isEven) //.filter(x -> x % 2 == 0)
                .forEach(System.out::println);

    }
}
