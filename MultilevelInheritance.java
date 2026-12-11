package week2workshop;

class Person {
    void displayInfo() {
        System.out.println("Person information.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("I am an employee.");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: IT");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Manager m = new Manager();

        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}