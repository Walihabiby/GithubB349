package Day22;

import java.util.*;

public class Collections02 {
    public static void main(String[] args) {

        String str = "John";
        System.out.println(str.hashCode());

        // HashSets
        /*

                HashSets keep elements unordered.

         */
        HashSet<String> hs = new HashSet<>();

        hs.add("John");
        hs.add("Mark");
        hs.add("Amy");
        hs.add("Dwayne");
        hs.add(null);

        System.out.println(hs.contains("Amy"));

        System.out.println(hs);

        HashSet<Integer> hs1 = new HashSet<>(Arrays.asList(1,2,3,4));
        hs1.add(5);
        hs1.add(6);
        hs1.add(7);
        System.out.println(hs1);

        // After Java 9
        Set<String> hs2 = Set.of("A","B","C","D"); //new HashSet<>();
        // hs2.add("X"); // UnsupportedOperationException, YOU CANNOT ADD NEW VALUES
        System.out.println(hs2);

        // LinkedHashSets
        /*

                Even though HashSets are unordered, LinkedHashSets are ordered.

         */
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("John");
        linkedHashSet.add("Amy");
        linkedHashSet.add("C");
        linkedHashSet.add("D");
        linkedHashSet.add("E");
        linkedHashSet.add(null);

        System.out.println(linkedHashSet);

        /*

                Retain all similar values between linkedHashSet and hs,
                then put it inside the linkedHashSet again

                ALL EARLIER INFORMATION WILL BE GONE.
         */

        linkedHashSet.retainAll(hs);
        System.out.println(linkedHashSet);

        // TreeSet
        /*

                TreeSet orders the given values and stores them that way.

                TreeSets do not accept nulls!

         */
        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("G");
        treeSet.add("X");
        treeSet.add("C");
        treeSet.add("A");
        treeSet.add("E");
        treeSet.add("E");
        // treeSet.add(null); // java.lang.NullPointerException
        System.out.println(treeSet);

    }
}
