package Day21;

public abstract class Honda {
    /*

            We will create an abstract method.
            - To be able to create an abstract method, your
            class needs to be abstract as well.

            If you want some specific methods to be overriden all the time,
            you can use abstract methods.
            (See Honda, Civic, Accord)
    */

    public void music(){
        System.out.println("Honda music playing");
    }

    // Abstract Method
    public abstract void engine();

}
