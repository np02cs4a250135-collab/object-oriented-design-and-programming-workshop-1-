package week4;
import java.io.FileReader;

public class Question5 {
    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("test.txt");
            file.close();
        } catch (Exception e) {
            System.out.println("Checked Exception: " + e);
        }
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }
    }
}