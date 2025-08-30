package Day22;

import java.util.*;

public class Collections04 {
    public static void main(String[] args) {

        /*

                Queue:
                    Follows up the FIFO structure
                        - LinkedLists
                        - PriorityQueue
                        - ArrayDeque

                Deque:
                    Follows up the FIFO and LIFO structure (both ends)

         */

        // List is flexible, we can work at the middle, front or the end.
        List<String> list = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        System.out.println(list);

        // Queue follows up the FIFO Structure (see its methods)
        Queue<String> qList = new LinkedList();
        qList.add("A");
        qList.add("B");
        qList.add("C");
        qList.add("D");
        qList.add("E");
        System.out.println(qList.peek()); // Get the first element
        System.out.println(qList.poll()); // Remove the first element
        System.out.println(qList.poll());

        // PriorityQueue: Follows up FIFO with priorities
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.add("John");
        pq.add("Mark");
        pq.add("Amy");
        pq.add("Bob");
        System.out.println(pq);

        // Deque: Follows up both the FIFO & LIFO structure
        // Deque lets us manage both sides (front, end)
        Deque<String> deque = new ArrayDeque();

        deque.add("A");
        deque.add("B");
        deque.add("C");
        deque.add("D");
        deque.add("E");


        deque.offerFirst("X"); // Adds X to the front

        deque.offerLast("Y"); // Adds Y to the end

        System.out.println(deque.pollLast());
        System.out.println(deque.pollFirst()); // .poll()

        System.out.println(deque);

    }
}
