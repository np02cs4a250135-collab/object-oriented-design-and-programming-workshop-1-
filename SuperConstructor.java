package week2workshop;

class SuperAnimal {
    SuperAnimal() {
        System.out.println("Animal created");
    }
}

class SuperDog extends SuperAnimal {
    SuperDog() {
        super();
        System.out.println("Dog created");
    }
}

public class SuperConstructor {
    public static void main(String[] args) {

        SuperDog d = new SuperDog();
    }
}
