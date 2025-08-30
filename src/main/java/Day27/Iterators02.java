package Day27;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Iterators02 {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        System.out.println(list);

        ListIterator<String> itr1 = list.listIterator();

        // Value change example
        while (itr1.hasNext()) {
            String element = itr1.next();
            System.out.println(element);
            itr1.set(element+"*");
        }
        System.out.println(list);

        System.out.println("-------------------------------------------------");
        // Print elements from right to left
        List<String> list2 = new ArrayList<>();
        list2.add("A");
        list2.add("B");
        list2.add("C");
        list2.add("D");
        list2.add("E");
        System.out.println(list2);

        ListIterator<String> itr2 = list2.listIterator();
        while (itr2.hasNext()){
            itr2.next();
        } // When this is done, the pointer is at the end of the list

        while (itr2.hasPrevious()){
            String str = itr2.previous();
            System.out.println(str);
        }


    }
}
