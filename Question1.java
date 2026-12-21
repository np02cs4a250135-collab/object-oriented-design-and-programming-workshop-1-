package week4;
public class Question1 {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e);
        }

        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("Error: StackOverflowError occurred");
        }
    }

    static void recursiveMethod() {
        recursiveMethod();
    }
}