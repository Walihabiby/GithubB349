package Day26;

import java.util.Scanner;

public class Enums02 {
    public static void main(String[] args) {

        Scanner plateCode = new Scanner(System.in);
        System.out.print("Enter your Platecode between 1 and 100: ");
        int code = plateCode.nextInt();

        if (code >= 1 && code <= 100) {
            for (PlateCodes city : PlateCodes.values()){
                if (city.getPlateCode() == code){
                    System.out.println("City: " + city.getCityName());
                }
            }

        }else{
            System.out.println("Invalid plate code. Enter the code between 1 and 100.");
        }

    }
}
