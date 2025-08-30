package Day14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Lists02 {
    public static void main(String[] args) {

        // Example 2: From a list with repeated elements, create a list with non-repeated elements.
        // [J, a, v, a, v] ==> [J, a, v]
        // char --> Character
        ArrayList<Character>repeatedList1 = new ArrayList<>();
        repeatedList1.add('J');
        repeatedList1.add('a');
        repeatedList1.add('v');
        repeatedList1.add('a');
        repeatedList1.add('v');
        System.out.println(repeatedList1);

        List<Character> nonRepeatedList = new ArrayList<>();

        for (Character c : repeatedList1){
            if (!nonRepeatedList.contains(c)){
                nonRepeatedList.add(c);
            }
        }
        System.out.println(nonRepeatedList);

        // Example 3: Create a String ArrayList and delete the elements containing "a".
        List<String> strings = new ArrayList<>();

        strings.add("Hello");
        strings.add("Test");
        strings.add("Car");

        for (int i=0; i<strings.size(); i++){

            if (strings.get(i).contains("a"))
                extracted(strings, i);

        }
        System.out.println(strings);


        // Extra
        // Another way to create a list
        /*

                Any list that's been created that way in earlier Java versions,
                would make this list to be treated like an Array.
                So no .add, no .remove



         */
        //List<Integer> list1 = new ArrayList<>();
        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
        List<Integer> list2 = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        System.out.println(list1);
        list1.add(2);
        System.out.println(list2);

    }

    private static void extracted(List<String> strings, int i) {
        strings.remove(i);
    }
}
