package week1workshop;

public class Qn12 {
class Rectangle {

    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle Width: " + width +
               ", Height: " + height;
    }
}

public class Main {
    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle(10, 5);

        System.out.println(rectangle1);
    }
}

}
