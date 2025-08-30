package Day28;

import java.util.ArrayList;
import java.util.List;

public class Lambda05 {
    public static void main(String[] args) {

        /*

                Create a method that finds the smallest
                even number greater than 7 in a given list
                2, 3, 4, 5, 11, 10, 14

         */
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(11);
        list.add(10);
        list.add(8);
        list.add(14);

        System.out.println(findSmallestEvenNumber(list));

        findSmallestEvenNumber2(list);


        /*

                Create a method that prints all the
                items of a list to console that does
                not start with the letter E

         */
        List<String> strList = new ArrayList<>();
        strList.add("Edward");
        strList.add("Ella");
        strList.add("James");
        strList.add("John");


        printList(strList);

        /*

                HW: Write the printList method using only lambda functions :)

         */

    }

    public static int findSmallestEvenNumber(List<Integer> list){

        int smallest = Integer.MAX_VALUE;
        for ( int i = 0; i < list.size() ; i++) {
            if ( list.get(i) % 2 == 0 && list.get(i) > 7 && list.get(i) < smallest )
                smallest = list.get(i);
        }
        return smallest;

    }

    public static void findSmallestEvenNumber2(List<Integer> list){

        int result = list.stream() // 2, 3, 4, 5, 11, 10, 14
                .filter(t -> t%2==0 && t>7) // 10, 8, 14
                .sorted() // 8, 10, 14
                .findFirst() // 8 (Optional Data Type) Optional<Integer>
                .get(); // 8 (Integer)

        System.out.println(result);

        // 2nd Way
        int result2 = list.stream() // 2, 3, 4, 5, 11, 10, 14
                .filter(t -> t%2==0 && t>7) // 10, 8, 14
                .sorted() // 8, 10, 14
                .reduce((t, u) -> t)
                .get();

        System.out.println(result2);


    }


    public static void printList(List<String> list){
        for ( String s : list){
            if(!s.startsWith("E"))
                System.out.println(s);
        }
    }


}
