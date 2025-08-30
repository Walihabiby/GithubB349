package Day14;

import java.util.ArrayList;
import java.util.List;

public class Lists01 {
    public static void main(String[] args) {

        // How do we create a list?
        // Java 6 and before
        ArrayList<Integer> numbers = new ArrayList<Integer>();

        // After Java 7
        ArrayList<Integer> numbers1 = new ArrayList<>();


        // How do we add an element into a list?
        numbers.add(5); // 0
        numbers.add(7); // 1
        numbers.add(9); // 2
        numbers.add(9); // 3
        numbers.add(9); // 4
        numbers.add(9); // 5
        System.out.println(numbers);

        numbers.add(4, 10);

        System.out.println(numbers);


        // How do we get the size of a list? (length)
        System.out.println(numbers.size());

        // How do we get a specific element?
        System.out.println(numbers.get(5));

        // How do we replace an element?
        numbers.set(5, 15);
        System.out.println(numbers);



        ArrayList<String> strList = new ArrayList<>();
        strList.add("A");
        strList.add("B");
        strList.add("C");
        strList.add("C");
        strList.add("D");
        strList.add("D");
        System.out.println(strList);

        // How do we remove an element?
        boolean isRemoved = strList.remove("C");
        System.out.println(isRemoved);
        System.out.println(strList);


        // How do we get the index of a value?
        System.out.println(strList.indexOf("A"));


        // Extra
        numbers.addFirst(5); // numbers.add(0, 5);
        numbers.addLast(5); // numbers.add(5);
        System.out.println(numbers);

        System.out.println("------------------------------------------------");
        // Example 1: Create an Integer ArrayList and change the odd values into 11
        // 33, 24, 15, 8, 9, 7, 2, 3
        ArrayList<Integer> values = new ArrayList<>();
        values.add(33);
        values.add(24);
        values.add(15);
        values.add(8);
        values.add(9);
        values.add(7);
        values.add(2);
        values.add(3);
        System.out.println(values);

        // 1st
        for (int i=0; i<values.size(); i++){

            if (values.get(i)%2 != 0)
                values.set(i, 11);

        }
        System.out.println(values);

        // 2nd
        for (Integer val : values){
            if (val%2 != 0)
                values.set(values.indexOf(val), 11);
        }
        System.out.println(values);


        // List
        //ArrayList<String> strings = new ArrayList<>();
        List<String> strings = new ArrayList<>();

    }
}
