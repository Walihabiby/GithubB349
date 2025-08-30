package Day26;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Iterators01 {
    public static void main(String[] args) {

        /*

                1- Iterators acts as the same way as loops
                2- They cannot have infinite loops
                3- There is no performance difference between iterators and loops
                4- Iterators are useful on changing/removing elements in a collection

                We have two types of iterators,
                1- Iterator:
                    Just being used for removing an element.
                    We cannot add/change elements with it.

                2- ListIterator:
                    You can remove, add or change elements with it.

                Note:
                    - Iterators are only capable of going from left to right
                       (from first element to the last)

                    - ListIterators are capable of going both ways

         */

        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        System.out.println(list);

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()){
            iterator.next(); // This will move the pointer to the right side
            iterator.remove(); // Removes the element that pointer points out to
        }
        System.out.println(list);

        System.out.println("----------------------------------------------");
        List<String> list2 = new ArrayList<>();
        list2.add("A");
        list2.add("B");
        list2.add("C");
        list2.add("D");
        list2.add("E");
        System.out.println(list2);

        Iterator<String> iterator2 = list2.iterator();

        // Go through the list, remove C.
        while (iterator2.hasNext()) {
            String item = iterator2.next();
            if (item.equals("C")) {
                iterator2.remove(); // Remove "C"
                break;
            }
        }

        System.out.println("After removal: " + list2);
    }
}
