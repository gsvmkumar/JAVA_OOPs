class Animal {

    String name = "Animal";

    Animal() {
        System.out.println("Animal Constructor");
    }

    Animal(String type) {
        System.out.println("Animal Parameterized Constructor : " + type);
    }

    void sound() {
        System.out.println("Animal makes sound");
    }

    void display() {
        System.out.println("Inside Animal display()");
    }
}

class Dog extends Animal {

    String name = "Dog";

    Dog() {

        // 1. Calling parent constructor
        super();

        System.out.println("Dog Constructor");
    }

    Dog(String breed) {

        // 2. Calling parameterized constructor
        // super("Mammal");

        System.out.println("Dog Breed : " + breed);
    }

    @Override
    void sound() {

        System.out.println("Dog Barks");

        // 3. Calling parent method
        super.sound();
    }

    void showNames() {

        // 4. Accessing parent variable
        System.out.println("Child Variable : " + name);

        System.out.println("Parent Variable : " + super.name);
    }

    void demo() {

        System.out.println("Inside Dog demo()");

        // 5. Calling parent method
        super.display();
    }
}

public class SuperKeywordDemo {

    public static void main(String[] args) {

        System.out.println("===== Constructor =====");
        Dog d1 = new Dog();

        System.out.println();

        Dog d2 = new Dog("Golden Retriever");

        System.out.println();

        System.out.println("===== Variables =====");
        d2.showNames();

        System.out.println();

        System.out.println("===== Methods =====");
        d2.sound();

        System.out.println();

        System.out.println("===== Another Parent Method =====");
        d2.demo();
    }
}