
package week2workshop;

class SuperVehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class SuperCar extends SuperVehicle {

    
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class SuperMethods {
    public static void main(String[] args) {

        SuperCar c = new SuperCar();
        
        c.start();
        
    }
}

