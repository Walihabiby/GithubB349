package Day19;

public class Animal {

    /*

            Inheritance: Having parent/child relationship.

            Why?
            --> Because, I would like to create connections between my classes
            and make use of their features in children classes as well.

            Example:
            Animal, eat/drink.
                - Bird: can eat/drink as well.
                - Cat: can eat/drink as well.
                ...

     */

    public void eat(){
        System.out.println("Animal is eating...");
    }

    public void drink(){
        System.out.println("Animal is drinking...");
    }

    public void sleep(){
        System.out.println("Animal is sleeping...");
    }

    /*

            Private methods cannot be overriden or used in any other class,
            having a child or parent relation doesn't change that.

     */
    private void animalSomething(){
        System.out.println("something...");
    }

    /*

            Any child of this class will eventually use the constructor of
            Animal

     */
    public Animal(){
        System.out.println("Animal is created");
    }

}
