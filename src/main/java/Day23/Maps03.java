package Day23;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Maps03 {
    public static void main(String[] args) {

        /*
                Example 2: In a given map, see if a user exists. If user does not
                exist, create a new user with those given values.

                    - Create a map
                    - Scanner (To get a username and password from the user)
                    - Rest of code
         */
        HashMap<String, Integer> userMap = new HashMap<>();
        userMap.put("John", 1234);
        userMap.put("Jane", 4321);
        userMap.put("Jack", 5678);
        userMap.put("Jill", 8765);
        System.out.println(userMap);


        System.out.println("Enter the Username and Password:");
        Scanner info = new Scanner(System.in);
        String username = info.nextLine();
        Integer password = info.nextInt();

        // 1st Way
        if (!userMap.containsKey(username)) {

            System.out.println("User does not exist. Creating a new user...");
            userMap.put(username, password);
            System.out.println(userMap);

        }

        // 2nd Way
        userMap.putIfAbsent(username, password);

    }
}
