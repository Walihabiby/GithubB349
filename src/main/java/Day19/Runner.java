package Day19;

import java.util.ArrayList;
import java.util.List;

public class Runner {
    public static void main(String[] args) {

        /*

                OOP:
                    1. Inheritance
                        - Having a parent/child relationship between classes.
                    2. Polymorphism
                        - Method Overloading
                            - Having several methods with the same name in different ways.
                        - Method Overriding
                            - Having the same method customized in several children classes.
                            - Using @Override is not obligated, but recommended for readability.
                    3. Encapsulation
                    4. Abstraction

         */

        Cat cat = new Cat();
        cat.eat();
        cat.drink();
        cat.meow();
        cat.sleep();

        Bird bird = new Bird();
        bird.eat();
        bird.drink();
        bird.sleep();


        // Upcasting/Downcasting (Type Casting for our custom classes)
        Cat cat2 = new Cat();

        // Upcasting. Cat has the datatype of its parent now.
        Animal cat1 = new Cat();
        Animal bird1 = new Bird();

        // A use case
        List<Animal> animals = new ArrayList<>();
        animals.add(cat1);
        animals.add(bird1);

        // Downcasting (Going from upper to lower)
        // Forcing cat1 to become an actual Cat object, rather than an Animal data type
        Cat cat3 = (Cat) cat1;


        // Check if an object is an instance of a class
        if (cat1 instanceof Bird){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }


    }
}
