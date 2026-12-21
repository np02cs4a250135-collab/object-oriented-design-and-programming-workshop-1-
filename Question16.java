package week4;
public class Question16 {

    static void check() {
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Exception caught in check method");

            throw e;
        }
    }

    public static void main(String[] args) {

        try {
            check();

        } catch (ArithmeticException e) {
            System.out.println("Exception rethrown and handled in main");
        }
    }
}