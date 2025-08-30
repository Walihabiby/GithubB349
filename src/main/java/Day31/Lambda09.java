package Day31;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Lambda09 {
    public static void main(String[] args) {

        // Read the lines of a text file using Lambda
        /*

                .lines(path): Will read the lines of the file provided as path.

         */
        try {
            Files.lines(Paths.get("src/main/java/homeworks/homework.txt"))
                    .forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        /*

                Files.lines opens up a resource process to read the content of a file,
                and for performance reasons, it is always the best practice to close that
                process once we are done with reading the file.

         */
        try (Stream<String> lines = Files.lines(Paths.get("src/main/java/homeworks/homework.txt"))) {

            lines.forEach(System.out::println);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Print everything in a file in capital letters
        try (Stream<String> lines = Files.lines(Paths.get("src/main/java/homeworks/homework.txt"))) {

            lines.map(String::toUpperCase)
                    .forEach(System.out::println);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("---------------------------------------------------------------------------");
        // Print if any line that starts with the letter "a"
        try (Stream<String> lines = Files.lines(Paths.get("src/main/java/homeworks/homework.txt"))) {

            System.out.println(lines.anyMatch(line -> line.startsWith("a")));

        } catch (IOException e) {
            System.out.println("Error!");
        }

        System.out.println("-----------------------------------------------");
        List<List<String>> nestedList = Arrays.asList(
                Arrays.asList("A", "B"),
                Arrays.asList("C", "D"),
                Arrays.asList("E", "F")
        );

        System.out.println(nestedList);

        // Write the code that prints the values that are equal to "A"
        for (List<String> list : nestedList)
            for (String s : list)
                if (s.equals("A"))
                    System.out.println(s);

        // If the task was to see if there was ANY "A"s, then you could write:
        for (List<String> list : nestedList)
            if (list.contains("A"))
                System.out.println("A");

        // LAMBDA
        nestedList.stream()
                .filter(t -> t.equals("A")) // t is equal to ["A","B"] or ["C,"D"] or ["E",F"]
                .forEach(System.out::println);

        /*

                If you have several layers of elements that needs to be processed,
                you can use flatMap() to collect them in a single stream

         */
        nestedList.stream() // [[A,B],[C,D],[E,F]]
                .flatMap(List::stream) // t -> t.stream() // [A,B,C,D,E]
                .filter(t -> t.equals("A"))
                .forEach(System.out::println);

        /*

                Return the different words used in a text file in a list.

         */
        try (Stream<String> lines = Files.lines(Paths.get("src/main/java/homeworks/homework.txt"))) {

            lines
                    .map(t-> t.split(" "))
                    .flatMap(Arrays::stream) // Now we put them in a single stream
                    .distinct()
                    .forEach(System.out::println);

        } catch (IOException e) {
            System.out.println("Error!");
        }

        // With removing the punctuations
        try (Stream<String> lines = Files.lines(Paths.get("src/main/java/homeworks/homework.txt"))) {

            lines
                    .map(t-> t.replaceAll("\\p{Punct}", ""))
                    .map(t-> t.split(" "))
                    .flatMap(Arrays::stream) // Now we put them in a single stream
                    .distinct()
                    .forEach(System.out::println);

        } catch (IOException e) {
            System.out.println("Error!");
        }

    }
}
