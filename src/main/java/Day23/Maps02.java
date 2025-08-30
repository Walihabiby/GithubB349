package Day23;

import java.util.HashMap;

public class Maps02 {
    public static void main(String[] args) {

        HashMap<String, Integer> ageMap = new HashMap<>();
        ageMap.put("John", 20);
        ageMap.put("Jane", 15);
        ageMap.put("Jack", 18);
        ageMap.put("Jill", 55);
        ageMap.put("Bob", 22);
        System.out.println(ageMap);

        // How to replace a value?
        // 1st: Replace right away
        ageMap.replace("Jill", 20);
        System.out.println(ageMap);

        // 2nd: With condition (if the old value is ...)
        ageMap.replace("Jane", 15, 19);
        System.out.println(ageMap);

        System.out.println("-------------------------------------");

        // Add a data if it doesn't exist
        ageMap.putIfAbsent("John", 10); // If John doesn't exist, add this
        System.out.println(ageMap);

        System.out.println("-------------------------------------");

        System.out.println(ageMap.get("X"));
        System.out.println(ageMap.getOrDefault("X", 0));

        // How to see if a map contains a specific key?
        System.out.println(ageMap.containsKey("John"));

        // How to see if a map contains a specific value?
        System.out.println(ageMap.containsValue(28));

        System.out.println("-------------------------------------");

        // How to remove a key-value pair?
        // 1st: Right away
        ageMap.remove("John");
        System.out.println(ageMap);

        // 2nd: With more control
        ageMap.remove("Jill", 30);
        System.out.println(ageMap);


    }
}
