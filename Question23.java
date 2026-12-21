package week4;
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidMarksException extends Exception {
    InvalidMarksException(String message) {
        super(message);
    }
}

public class Question23 {

    static void check(int age, int marks)
            throws InvalidAgeException, InvalidMarksException {

        if (age < 18) {
            throw new InvalidAgeException("Invalid age");
        }

        if (marks < 40) {
            throw new InvalidMarksException("Marks are too low");
        }

        System.out.println("Valid information");
    }

    public static void main(String[] args) {

        try {
            check(20, 30);

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());

        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}