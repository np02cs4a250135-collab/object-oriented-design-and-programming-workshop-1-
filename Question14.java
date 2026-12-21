package week4;
public class Question14 {
    public static void main(String[] args) {

        try {
            int[] arr = {10, 20, 30};

            int result = arr[5] / 0;

            System.out.println(result);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception handled: " + e);
        }
    }
}