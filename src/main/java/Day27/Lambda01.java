package Day27;

import java.util.ArrayList;
import java.util.List;

public class Lambda01 {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        printElements(list);

        printElements2(list);

        printEven(list);

        printEven2(list);

        printOddSquares(list);

        printOddSquares2(list);

    }

    // Print elements of a list in a single line
    public static void printElements(List<Integer> list) {

        for (Integer i : list){
            System.out.print(i+" ");
        }
        System.out.println();

    }

    // Lambda way
    public static void printElements2(List<Integer> list){

        // .stream(): Will get collections into a stream and let us work on them
        list.stream().forEach(t -> System.out.print(t+" "));
        System.out.println();

    }

    // Print all even values of a list in a single line
    public static void printEven(List<Integer> list){

        for (Integer i : list){
            if (i % 2 == 0)
                System.out.print(i+" ");
        }
        System.out.println();

    }

    public static void printEven2(List<Integer> list){

        // .filter(): To add conditions / filter down values
        list.stream().filter(t -> t%2 == 0).forEach(t -> System.out.print(t+" "));
        System.out.println();

    }

    // Print all odd values as their squared version in a list
    public static void printOddSquares(List<Integer> list){

        for (Integer i : list){
            if (i % 2 !=0){
                System.out.print((i*i)+" ");
            }
        }
        System.out.println();

    }

    public static void printOddSquares2(List<Integer> list){

        list.stream()
                .filter(val -> val%2 != 0)
                .forEach(val -> System.out.print((val*val)+" "));
        System.out.println();


        // With .map(), you can transform values into something else, before using them
        list.stream()
                .filter(val -> val%2 != 0)
                .map(val -> val * val)
                .forEach(val -> System.out.print(val+" "));

        System.out.println();

    }


}
