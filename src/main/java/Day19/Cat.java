package Day19;

public class Cat extends Animal{

    public void meow(){
        System.out.println("meow");
    }

    // Method overriding
    @Override
    public void eat() {
        // super: Basically indicates the upper-class (parent class)
        //super.eat();
        System.out.println("Cat is eating.");
    }

    // Constructor
    public Cat(){
        // super(): Goes to the upper constructor (parent's constructor),
        // writing it is not necessary (it is there by default)
        super();
        System.out.println("cat");
    }

}
