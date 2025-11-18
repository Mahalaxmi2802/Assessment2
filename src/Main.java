public class Main {
    public static void main(String[] args) {

        //1st question
        Dog d = new Dog();

        System.out.println();
        d.sound();

        System.out.println();
        d.printTypes();

      // 2nd question
        Bankaccount b = new Bankaccount();
        b.showHolder();

      // 3rd question
        Student s = new Student();


        s.setName("John");
        s.setAge(19);
        s.setRoll_no(101);

        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Age: " + s.getAge());
        System.out.println("Student Roll No: " + s.getRoll_no());

    // 4th question

        Shape s1 = new Circle();    // object of Circle
        Shape s2 = new Rectangle(); // object of Rectangle

        s1.display();
        s1.draw();

        System.out.println();

        s2.display();
        s2.draw();

     // 5th question

        Cat c = new Cat();

        c.eat();
        c.sleep();
        c.meows();
    }

}