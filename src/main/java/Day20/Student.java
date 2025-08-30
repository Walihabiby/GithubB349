package Day20;

public class Student {

    /*

            Creating a class (POJO Class)

                1. Variables / Fields
                2. Constructor
                3. Methods
                4. Getters / Setters
                5. toString (Optional)

     */

    // 1. Variables / Fields
    private int id;

    private String name;

    private String email;

    private String address;

    // 2. Constructor
    public Student(int id, String name, String email, String address) {
        this.address = address;
        this.email = email;
        this.name = name;
        this.id = id;
    }

    // 3. Methods
    // ...
    public void printName(){
        System.out.println(this.name);
    }


    // 4. Getters / Setters
    /*

            If you'd like to get a private variable, you can create a getter for it.
            If you'd like to set (modify) a private variable, you can create a setter for it.

     */
    public int getId() {
        return id;
    }

    /*
            In real applications, we never change id. So you can just remove it.
     */
    //public void setId(int id) {
    //    this.id = id;
    //}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
