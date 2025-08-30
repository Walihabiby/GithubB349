package Day30MiniProject;

import java.util.ArrayList;
import java.util.List;

public class Student {

    // POJO Class
    /*

            1- Variables/Fields
            2- Constructors
            3- Methods
            4- Getter / Setters
            5- toString

     */

    private int id;

    private String name;

    private List<Double> grades = new ArrayList<>();

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Method to add a grade to the student
    public void addGrade(double grade){
        grades.add(grade);
    }

    // Method to get the average grade of the student
    public double getAverage() {
        /*
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
         */

        return grades.stream()
                .mapToDouble(Double::doubleValue) // Mapping all stream to double
                .average()
                .orElse(0.0);

    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Double> getGrades() {
        return grades;
    }




    // Setters: Add if you want to modify any existing values


    // toString
    @Override
    public String toString() {
        return "ID: "+id+" | Name: "+name+" | Grades: "+grades+" | Average Score: "+getAverage();
    }
}
