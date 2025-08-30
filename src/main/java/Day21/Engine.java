package Day21;

public interface Engine {

    /*

            You don't have to write abstract, since they are already
                abstract by default.

     */

    // final, public and static keywords are unnecessary in interfaces, they are there by default.
    final public static int price = 5000;

    int cost = 4000;

    // public and abstract are unnecessary in interfaces, they are already public and abstract by default
    public void eco();

    void turbo();

    void run();

    /*

            default keyword:
                - To create a method with a body
                - Acts as a normal method
                - Can be overriden

            static keyword:
                - To create a static method with a body
                - Acts as a normal static method
                - Cannot be overriden (Since static methods cannot be overriden, they are class-level anyway)

     */
    default void speed(){
        System.out.println("300km/h");
    }

    static void power(){
        System.out.println("400HP");
    }





}
