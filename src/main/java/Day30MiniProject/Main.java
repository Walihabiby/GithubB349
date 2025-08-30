package Day30MiniProject;

import java.util.Scanner;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true){

            System.out.println("\n-------------- Student Manager --------------");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade");
            System.out.println("3. Show all Students");
            System.out.println("4. Exit");
            System.out.print("Select option: ");
            String option = sc.nextLine().trim();

            switch(option){

                case "1":
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt(); // \n

                    sc.nextLine(); // Handle the \n input from nextInt

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    manager.addStudent(id, name);
                    System.out.println("Student added!");
                    break;
                case "2":
                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    Optional<Student> foundStudent = manager.findStudent(studentId);
                    if (foundStudent.isPresent()){ // If student not found, this would be false. Else, true.
                        System.out.print("Enter the grade (0-100): ");
                        double grade = sc.nextDouble(); // \n
                        if (grade < 0 || grade > 100){
                            System.out.println("Invalid grade!");
                            break;
                        }
                        // foundStudent.get(): You are getting the exact Student data from Optional<Student>
                        foundStudent.get().addGrade(grade);
                        System.out.println("Grade added!");

                    }else{
                        System.out.println("Student not found!");
                    }

                    sc.nextLine();

                    break;
                case "3":
                    manager.showAllStudents();
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    return;

            }

        }

    }
}


/*

            Example Alternative if Optional was not used:

                    Student foundStudent = manager.findStudent(studentId);
                    if (foundStudent != null){ // If student not found, this would be false. Else, true.
                        System.out.print("Enter the grade (0-100): ");
                        double grade = sc.nextDouble();
                        if (grade < 0 || grade > 100){
                            System.out.println("Invalid grade!");
                            break;
                        }
                        foundStudent.addGrade(grade);
                        System.out.println("Grade added!");
                    }else{
                        System.out.println("Student not found!");
                    }


 */