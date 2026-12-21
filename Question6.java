package week4;
import java.util.Scanner;

class NegativeNumberException extends Exception {
    NegativeNumberException(String message) {
        super(message);
    }
}

public class Question6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            if (number < 0) {
                throw new NegativeNumberException("Negative number is not allowed");
            }

            System.out.println("Number: " + number);

        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}