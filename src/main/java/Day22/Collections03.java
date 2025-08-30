package Day22;

import java.util.HashSet;
import java.util.TreeSet;

public class Collections03 {
    public static void main(String[] args) {

        // Example 1 : Store student email addresses in a natural order.
        /*

                1- Two students cannot have the same email addresses. (Which indicates sets)
                2- Natural order is mentioned

                --> TreeSet

         */

        long t1 = System.nanoTime();
        //System.out.println(t1);

        // 1st Way
        TreeSet<String> emails = new TreeSet<>();
        emails.add("c@b.com");
        emails.add("a@b.com");
        emails.add("b@b.com");
        emails.add("e@b.com");
        emails.add("d@b.com");

        long t2 = System.nanoTime();
        //System.out.println(t2);
        System.out.println("TreeSet Solution Speed: "+ (t2-t1)); // 219300 // Seconds: 0.0002193

        System.out.println(emails);


        long t3 = System.nanoTime();
        // 2nd Way
        HashSet<String> emailsHashSet = new HashSet<>();
        emailsHashSet.add("c@b.com");
        emailsHashSet.add("a@b.com");
        emailsHashSet.add("b@b.com");
        emailsHashSet.add("e@b.com");
        emailsHashSet.add("d@b.com");

        TreeSet<String> emailsTreeSet = new TreeSet<>(emailsHashSet);

        long t4 = System.nanoTime();
        System.out.println("HashSet and TreeSet Solution Speed: "+ (t4-t3)); // 64000

        System.out.println(emailsTreeSet);


    }
}
