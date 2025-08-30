package Day24;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Exceptions03 {
    public static void main(String[] args) {

        /*

                FileInputStream: To get files as inputs (To read / process files)
                    - Files are read byte-by-byte.

                - While reading files, ASCII values are being used.
                    - InputStream reads the file per character
                    - If the stream encounters a character, it returns the character itself.
                    BUT
                    - If the stream does not encounter any character, it returns -1.

         */


        try {
            FileInputStream fis = new FileInputStream("src/main/java/Day24/readme.txt");

            // This prints: el,hwaeyu￿
            //while (fis.read() != -1){
            //    System.out.print((char) fis.read());
            //}

            int k = 0;
            while ((k = fis.read()) != -1){
                System.out.print((char) k);
            }


        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("I/O Exception");
        }

    }
}
