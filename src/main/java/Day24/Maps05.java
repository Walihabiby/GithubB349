package Day24;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.concurrent.ConcurrentHashMap;

public class Maps05 {
    public static void main(String[] args) {

        HashMap<String, Integer> people = new HashMap<>();
        people.put("John", 90);
        people.put("Jane", 80);
        people.put("Bob", 85);

        people.put(null, 90);

        System.out.println(people);


        // THREAD-SAFE MAPS
        Hashtable<String, Integer> people2 = new Hashtable<>();
        people2.put("John", 90);
        people2.put("Jane", 80);
        people2.put("Bob", 85);

        //.NullPointerException: Cannot invoke "Object.hashCode()" because "key" is null
        //people2.put(null, 90);

        System.out.println(people2);


        // ConcurrentHashMap
        ConcurrentHashMap<String, Integer> people3 = new ConcurrentHashMap<>();
        people3.put("John", 90);
        people3.put("Jane", 80);
        people3.put("Bob", 85);

        //.NullPointerException
        //people3.put(null, 90);

        System.out.println(people3);

    }
}
