package Day30MiniProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public void addStudent(int id, String name){
        /*
        Student student = new Student(id, name);
        students.add(student);
         */

        students.add(new Student(id,name));

    }

    // Find a student by id
    /*
    public Student findStudent(int id){
        for (Student student : students){
            if (student.getId() == id){
                return student;
            }
        }
        return null;
    }
     */

    public Optional<Student> findStudent(int id){
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }


    // Find students by name
    /*
    public List<Student> findStudentsByName(String name){

        List<Student> foundStudents = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().equals(name)){
                foundStudents.add(s);
            }
        }

        return foundStudents;

    }
     */

    public List<Student> findStudentsByName(String name){
        /*
        List<Student> foundStudents = new ArrayList<>();
        return students.stream()
                .filter(s -> s.getName().equals(name))
                .forEach(s -> foundStudents.add(s));
         */

        // Better Way
        return students.stream()
                .filter(s -> s.getName().equals(name))
                .collect(Collectors.toList());

    }


    // Get All Students
    public void showAllStudents(){
        if (students.isEmpty()){
            System.out.println("No students found.");
        }else{
            for (Student s : students){
                System.out.println(s);
            }
        }
    }


}
