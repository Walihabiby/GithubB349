package Day20;

public class Main {
    public static void main(String[] args) {

        Car car = new Car();
        //Car.carCount++; // Car.carCount+=1

        Car car1 = new Car();
        //Car.carCount++; // Car.carCount+=1

        Car car2 = new Car();
        //Car.carCount++; // Car.carCount+=1

        Car car3 = new Car();

        System.out.println(Car.carCount);

        System.out.println("--------------------------------------------");

        Student student = new Student(1, "John", "john@example.com", "New York");
        student.printName();

        System.out.println(student.getId());
        System.out.println(student.getName());
        System.out.println(student.getEmail());
        System.out.println(student.getAddress());

        student.setName("Mark");
        System.out.println(student.getName());



        student.setEmail("xyz@example.com");
        System.out.println(student.getEmail());

        System.out.println("----------------------------------------------------------");
        Student1 std1 = new Student1(123, "MArk", "Mark@xyz.com", "Austria");
        Student1 std2 = new Student1(456,"Annika", "Annika@xyz.com", "Germany");
        System.out.println(Student1.student1Count);
        System.out.println(std1.getName());
        System.out.println(std1.getAddress());
        System.out.println(std1.getEmail());
        System.out.println(std1.getId());
        System.out.println(std2.getName());
        System.out.println(std2.getAddress());
        System.out.println(std2.getEmail());
        System.out.println(std2.getId());

    }
}
