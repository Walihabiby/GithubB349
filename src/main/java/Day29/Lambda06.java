package Day29;

import java.util.*;
import java.util.stream.Collectors;

public class Lambda06 {
    public static void main(String[] args) {

        /*

                Write a method that converts all elements
                with more than 5 characters to uppercase
                and returns these elements as a new list

                Jonathan, Harry, John, James, ...

         */

        List<String> list = new ArrayList<>();
        list.add("Jonathan");
        list.add("Harry");
        list.add("John");
        list.add("James");
        System.out.println(convertToUpperCaseIfMoreThanFive(list));

        List<String> newList = convertToUpperCaseIfMoreThanFive2(list);
        System.out.println(newList);

        /*

                Write a method that gets all the unique
                elements in a List<String>, converts
                them to uppercase letters, and prints
                them to the console in alphabetical
                order.

         */
        List<String> uniqueElements = new ArrayList<>();
        uniqueElements.add("one");
        uniqueElements.add("two");
        uniqueElements.add("three");
        uniqueElements.add("three");
        uniqueElements.add("three");
        uniqueElements.add("three");
        uniqueElements.add("four");
        uniqueElements.add("five");
        uniqueElements.add("six");

        printUniqueUpperCaseSorted(uniqueElements);
        printUniqueUpperCaseSorted2(uniqueElements);


        /*

                Write a method that gets all the unique
                elements in a List<String>, converts
                them to uppercase letters, and prints
                them to the console on their length order.

         */
        List<String> uniqueElements2 = new ArrayList<>();
        uniqueElements2.add("Jonathan");
        uniqueElements2.add("John");
        uniqueElements2.add("Jack");
        uniqueElements2.add("Amy");

        printUniqueUpperCaseSortedByLength(uniqueElements2);
        printUniqueUpperCaseSortedByLength2(uniqueElements2);


    }

    public static List<String> convertToUpperCaseIfMoreThanFive(List<String> list) {

        List<String> newList = new ArrayList<>();

        for (String str : list) {

            if (str.length() > 5) {
                newList.add(str.toUpperCase());
                System.out.println(str.toUpperCase());
            }
        }

        return newList;

    }

    public static List<String> convertToUpperCaseIfMoreThanFive2(List<String> list) {

        /*
        List<String> newList = new ArrayList<>();

        list.stream()
                .filter(str -> str.length() > 5)
                .map(str -> str.toUpperCase())
                .forEach(newList::add);

        return newList;
         */

        // 2nd Way
        return list.stream()
                .filter(str -> str.length() > 5)
                .map(str -> str.toUpperCase())
                .collect(Collectors.toList());

    }


    public static void printUniqueUpperCaseSorted(List<String> list){
        Set<String> uniqueSet = new HashSet<>(list);

        // Add unique elements
        for (String str : list){
            uniqueSet.add(str);
        }

        // Store it in a new list
        List<String> newList = new ArrayList<>();
        for (String str : uniqueSet){
            newList.add(str.toUpperCase());
        }

        Collections.sort(newList);
        System.out.println(newList);

        //for (String str : newList){
        //    System.out.println(str);
        //}

    }

    public static void printUniqueUpperCaseSorted2(List<String> list){

        list.stream()
                .distinct() // Gets the unique values
                .map(str -> str.toUpperCase()) // Makes them uppercase letters
                .sorted() // Sorts them
                .forEach(System.out::println);

    }

    public static void printUniqueUpperCaseSortedByLength(List<String> list){

        Set<String> uniqueSet = new HashSet<>(list);

        // Add unique elements
        for (String str : list){
            uniqueSet.add(str);
        }

        // Store it in a new list
        List<String> newList = new ArrayList<>();
        for (String str : uniqueSet){
            newList.add(str.toUpperCase());
        }

        // Sorting by length (Selection Sort)
        for (int i=0; i<newList.size()-1; i++){
            for (int j = i+1; j<newList.size(); j++){
                if (newList.get(i).length() > newList.get(j).length()){

                    String temp = newList.get(i);
                    newList.set(i, newList.get(j));
                    newList.set(j, temp);

                }
            }
        }

        System.out.println(newList);

    }

    public static void printUniqueUpperCaseSortedByLength2(List<String> list){

        // 1st Way
        list.stream()
                .map(str -> str.toUpperCase())
                .sorted(Comparator.comparing(str -> str.length()))
                .forEach(System.out::print);

        System.out.println();
        // 2nd Way
        list.stream()
                .map(str -> str.toUpperCase())
                .sorted(Comparator.comparing(String::length))
                .forEach(System.out::print);

        System.out.println();

        // 3rd Way
        list.stream()
                .map(str -> str.toUpperCase())
                .sorted(Comparator.comparing(String::length))
                .forEach(Utils::printWithSpace); // .forEach(t -> Utils.printWithSpace(t));

        System.out.println();


    }




}
