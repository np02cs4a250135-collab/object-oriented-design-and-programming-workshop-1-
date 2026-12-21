package week4;
class MyCheckedException extends Exception {

    MyCheckedException(String message) {
        super(message);
    }
}

public class Question17 {

    static void checkNumber(int number) throws MyCheckedException {

        if (number < 0) {
            throw new MyCheckedException("Negative number detected");
        }

        System.out.println("Positive number");
    }

    public static void main(String[] args) {

        try {
            checkNumber(-5);

        } catch (MyCheckedException e) {
            System.out.println(e.getMessage());
        }
    }
}