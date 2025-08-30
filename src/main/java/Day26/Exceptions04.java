package Day26;

public class Exceptions04 {
    public static void main(String[] args) {

        readFile("test.txt");

    }

    public static void readFile(String path){

        try{

            System.out.println("Reading the file "+path);

        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException");
        } finally{
            System.out.println("Disconnect from the database.");
        }

    }

}
