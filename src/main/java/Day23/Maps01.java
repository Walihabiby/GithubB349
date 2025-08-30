package Day23;

import java.util.*;

public class Maps01 {
    public static void main(String[] args) {

        /*

                HashMaps follow the Key:Value structure.
                HashMaps store content unordered.

                "name":"John"


                "age":20


                "isStudent":true

         */

        // HashMap: Stores entryset with random order
        HashMap<String, String> map = new HashMap<>();

        // We use .put() to put an element
        map.put("name", "John");
        map.put("age", "20");
        map.put("pass", "1234");

        // When you put a new element with the same key, the value will be overwritten.
        map.put("pass", "238471283");

        System.out.println(map);


        // How to get the keys?
        // Remember: Keys are treated as sets
        Set<String> keys = map.keySet();
        System.out.println(keys);

        // How to get the values?
        Collection<String> values = map.values();
        System.out.println(values);

        // Get the name value from the map
        String name = map.get("name");
        System.out.println(name);

        System.out.println("----------------------------");
        // Exercise 1: Find the average of ages in an EntrySet
        /*

                1- Create a map with 5 elements inside of it
                (which has to contain age information)

                2- Find the average of ages.

         */

        // <String, Integer>
        Map<String, Integer> people = new HashMap<>();
        people.put("Ahmad", 25);
        people.put("Bob", 30);
        people.put("Diana", 28);
        System.out.println(people);

        double sum = 0;
        for (Integer age : people.values()){
            sum = sum + age; // sum += age
        }

        double average = sum / people.size();

        System.out.println("Average age: " + average);


    }
}
