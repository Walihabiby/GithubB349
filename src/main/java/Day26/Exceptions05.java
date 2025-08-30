package Day26;

public class Exceptions05 {
    public static void main(String[] args) {

        enterStudentGrade(-5);

    }

    public static void enterStudentGrade(int grade){

        if (grade > 0  &&  grade < 100) {
            System.out.println("Grade is within a valid range.");
        } else {
            throw new InvalidStudentGradeException("Grade is not within a valid range.");
        }

    }

}
