package week4;
import java.io.FileReader;
import java.io.IOException;

public class Question21 {
    public static void main(String[] args) {

        FileReader file = null;

        try {
            file = new FileReader("test.txt");

            System.out.println("File opened successfully");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());

        } finally {

            try {
                if (file != null) {
                    file.close();
                    System.out.println("File closed successfully");
                }

            } catch (IOException e) {
                System.out.println("Error closing file");
            }
        }
    }
}