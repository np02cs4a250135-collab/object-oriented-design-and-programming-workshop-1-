package week2workshop;

class Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {
 
    void start() {
        System.out.println("Car started.");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}
