class Animal {

    void sound() {
        System.out.println("Animals make sounds");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class MethodOverridingDemo {

    public static void main(String[] args) {

        // Dog dog = new Dog();
        // Animal dog = new Dog();
        Animal dog = new Animal();

        dog.sound();
    }
}