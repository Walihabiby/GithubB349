package Day12;

public class Arrays02 {
    public static void main(String[] args) {

        /*
                Example 1: Create a String array, add 5 elements to it, all elements have to
                    display the sum of the number of characters it contains.


                    New York: 8
                    Warsaw: 6
                    London: 6
         */
        //String[] cities = new String[10]
        //String[] cities = new String[]{"..",".."};
        String[] cities = {"New York", "Warsaw", "London", "Madrid", "San Francisco"};

        // 1
        for (int i=0; i<cities.length; i++){
            System.out.println(cities[i]+": "+cities[i].length());
        }

        // 2
        for (int i=0; i<cities.length; i++){
            String city = cities[i];
            System.out.println(city+": "+city.length());
        }

        // 3
        for (int i=0; i<cities.length; i++){
            String city = cities[i];
            int cityLength = city.length();
            System.out.println(city+": "+cityLength);
        }

        /*

                For-Each:

                for (DataType name : array){
                    ...
                }

         */

        System.out.println("------------------------------------------");
        // 4: For-Each
        for (String city : cities){
            System.out.println(city+": "+city.length());
        }




    }
}
