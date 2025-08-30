package Day22;

import java.util.*;

public class Collections01 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        // List is the parent of ArrayList
        List<String> list2 = new ArrayList<>();

        // Cannot do this!
        // List<String> list3 = new List<String>();

        /*

                ArrayLists vs. LinkedLists:

                    LinkedLists use nodes that have pointers
                        that tells what element it has after itself.

                    LinkedLists use more memory.

                    - When you want to search for an element
                        LinkedLists are slower

                    - When you want to add/remove an element
                        LinkedLists are faster
                            - Since we are talking about connected nodes
                            with pointers now

         */

        LinkedList<String> linkedList = new LinkedList<>();

        // To add a value
        linkedList.add("A");
        linkedList.add("B");
        linkedList.add("C");
        linkedList.add("D");
        linkedList.add(null);

        System.out.println(linkedList);

        // Quicker way
        LinkedList<String> linkedList2 = new LinkedList<>(Arrays.asList("A", "B", "C"));
        System.out.println(linkedList2);

        // After Java 9
        LinkedList<String> linkedList3 = new LinkedList<>(List.of("A", "B", "C"));
        System.out.println(linkedList3);

        linkedList3.add("A");
        linkedList3.add(2, "B");

        // Adds to the beginning
        linkedList3.addFirst("B");

        // Adds to the end
        linkedList3.addLast("B");

        // .remove() will remove the element once it sees it.
        boolean isRemoved = linkedList3.remove("B");

        System.out.println(isRemoved);


        // To remove all B's
        // .singleton("B") will create a set (collection) with value B inside of it
        // Since removeAll() requires a collection parameter, this is a good way to go.
        linkedList3.removeAll(Collections.singleton("B"));

        // To retrieve the very first element
        System.out.println(linkedList3.peek());

        // To remove the very first element
        // .poll() returns the element itself before it removes it

        String removedElement = linkedList3.poll();
        System.out.println("Removed Element: "+ removedElement);

        //System.out.println(linkedList3.poll());


        System.out.println(linkedList3);


    }
}
