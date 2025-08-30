package Day20;

public class Student1 {

/*

    Example 1:
        You will be managing students.
        In the software, we are expected to keep the record of
        students count.
            - So, each time a new student is created, you will
            keep the record of it.

*/

    private int id;
    private String name;
    private String email;
    private String address;
    public static int student1Count = 0;


    public Student1(int id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    {
        System.out.println("Students Counts");
        Student1.student1Count++;
    }

    public int getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

}
