abstract class Animall {

    void eat() {
        System.out.println("Animals eat food");
    }

    void sleep() {
        System.out.println("Animals need sleep");
    }
}

class Cat extends Animall {

    void meows() {
        System.out.println("Cat meows");
    }
}

