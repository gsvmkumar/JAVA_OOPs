class Animal {

    void eat() {
        System.out.println("Animal Eats");
    }

    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog Barks");
    }

    void bark() {
        System.out.println("Dog Barking...");
    }
}

public class UpcastingDemo {

    public static void main(String[] args) {

        Animal a = new Dog();

        a.eat();      // Parent method

        a.sound();    // Overridden method

        // a.bark();  // Uncomment and observe the compiler error
    }
}