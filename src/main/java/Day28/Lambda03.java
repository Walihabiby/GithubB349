package Day28;

import java.util.ArrayList;
import java.util.List;

public class Lambda03 {
    public static void main(String[] args) {

        // Example: Create a method that calculates the sum of all values in a list
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(calculateSum(list));
        System.out.println(calculateSum2(list));


        printEven(list);

    }

    public static int calculateSum(List<Integer> list) {
        int sum = 0;
        for (int number : list) {
            sum += number;
        }
        return sum;
    }

    public static int calculateSum2(List<Integer> list){

        int result = list.stream()
                .reduce(0, (a,b) -> a + b);

        return result;

    }

    // Method Reference
    // ::
    public static void printEven(List<Integer> list){
        /*
        list.stream()
                .filter(t -> t % 2 == 0)
                .forEach(t -> System.out.print(t + " "));
         */
        list.stream()
                .filter(t -> t % 2 == 0)
                .forEach(System.out::print);
        System.out.println();

    }


}
