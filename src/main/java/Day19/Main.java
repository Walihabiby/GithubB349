package Day19;

public class Main {
    public static void main(String[] args) {

        Student student = new Student();
        student.name = "John Doe";
        System.out.println(student.name);

        Student student2 = new Student("John", "New York", "john@example.com", "123456789");
        student2.name = "XYZ";
        System.out.println(student2.name);

        // To print the student object
        System.out.println(student2);



        student.studentCount++; // student.studentCount += 1
        System.out.println(Student.studentCount);

        System.out.println(Student.studentCount);

        Student.studentCount++;
        System.out.println(student2.studentCount);


        // Usage of objects is unnecessary for static variables/methods.
        student.hello();
        student2.hello();

        // Use this instead!
        Student.hello();

    }
}
