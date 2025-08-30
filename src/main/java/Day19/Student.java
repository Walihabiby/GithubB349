package Day19;

public class Student {

    /*

            public:
                - Available to all other classes
                - Can be accessed by anywhere, anything.

            private:
                - Only available to that specific class (wherever it's written)
                - Cannot be accessed by just anywhere, anything else.w

            protected:
                - Only accessible by their package and family members.

            default:
                - Only accessible by their package classes (Classes inside the same package)

     */

    // Variables / Fields
    public String name;

    public String address;

    // If you don't provide any keywords, it'll be assigned as "default" by default
    String email;

    private String idNumber;


    /*

        Static Variables:
            Static variables stay the same for all the instances (objects) you create
            from that specific class.

            - Static variables belong to the class itself, while non-static variables belong to
            the object it's been used on.

     */
    static int studentCount = 0;


    // Constructor
    public Student(){

    }

    public Student(String name, String address, String email, String idNumber) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.idNumber = idNumber;
    }


    public static void hello(){
        System.out.println("Hello!");
    }


    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                ", idNumber='" + idNumber + '\'' +
                '}';
    }

}
