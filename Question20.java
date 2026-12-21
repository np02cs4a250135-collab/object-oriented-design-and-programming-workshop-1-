package week4;
public class Question20 {
    public static void main(String[] args) {

        try {
            try {
                int result = 10 / 0;

            } catch (ArithmeticException e) {

                throw new Exception("Calculation failed", e);
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

            System.out.println("Cause: " + e.getCause());
        }
    }
}