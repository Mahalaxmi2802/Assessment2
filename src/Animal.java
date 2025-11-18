public class Animal {

    String type = "Animal";

    Animal() {
        System.out.println("Animal constructor called");
    }

    void sound() {
        System.out.println("Animals make sounds");
    }
}

class Dog extends Animal {
    String type = "Dog";

    Dog() {
        super();
        System.out.println("Dog constructor called");
    }

    @Override
    void sound() {
        super.sound();
        System.out.println("Dogs bark");
    }

    void printTypes() {
        System.out.println("Parent type: " + super.type);
        System.out.println("Child type: " + this.type);
    }
}


