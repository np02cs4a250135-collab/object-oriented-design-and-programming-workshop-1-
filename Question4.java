package week4;
public class Question4 {
    public static void main(String[] args) {

        try {
            int a = 10 / 0;

            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);

            String name = null;
            System.out.println(name.length());

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");

        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        }
    }
}