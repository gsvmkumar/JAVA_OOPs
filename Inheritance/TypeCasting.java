class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }

    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    void wagTail() {
        System.out.println("Dog wags tail");
    }
}

public class TypeCasting {

    public static void main(String[] args) {

        System.out.println("===== UPCASTING =====");

        Animal a = new Dog();      // Upcasting

        a.sound();                 // Overridden method
        a.eat();                   // Parent method

        // a.wagTail();            // Compile Error

        System.out.println();

        System.out.println("===== DOWNCASTING =====");

        Dog d = (Dog) a;

        d.sound();
        d.eat();
        d.wagTail();

        System.out.println();

        System.out.println("===== INSTANCEOF =====");

        System.out.println(a instanceof Animal);
        System.out.println(a instanceof Dog);

        Animal a2 = new Animal();

        System.out.println(a2 instanceof Dog);

        System.out.println();

        System.out.println("===== INVALID DOWNCAST =====");

        Animal a3 = new Animal();

        // Dog d2 = (Dog) a3;   // Runtime Exception

        if(a3 instanceof Dog) {
            Dog d2 = (Dog) a3;
            d2.wagTail();
        }
        else {
            System.out.println("Cannot downcast Animal to Dog");
        }

    }
}