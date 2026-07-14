// File Name : MethodOverriding.java

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }

    void eat() {
        System.out.println("Animal is eating");
    }

}

class Dog extends Animal {

    // Method Overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    void bark() {
        System.out.println("Dog is barking");
    }

}

public class MethodOverriding {

    public static void main(String[] args) {

        System.out.println("========== CASE 1 ==========");
        System.out.println("Dog d = new Dog();");

        Dog d = new Dog();

        d.sound();     // Dog's overridden method
        d.eat();       // Inherited from Animal
        d.bark();      // Dog's own method

        /*
         Object Created : Dog
         Reference Type : Dog

         Output:
         Dog barks
         Animal is eating
         Dog is barking
        */


        System.out.println("\n========== CASE 2 ==========");
        System.out.println("Animal a = new Dog();");

        Animal a = new Dog();

        a.sound();     // Runtime Polymorphism
        a.eat();       // Inherited method

        // a.bark();   // Compile-Time Error

        /*
         Object Created : Dog
         Reference Type : Animal

         sound() is overridden.

         Compiler:
         Animal has sound() → OK

         Runtime:
         Object is Dog
         Therefore Dog's sound() executes.
        */


        System.out.println("\n========== CASE 3 ==========");
        System.out.println("Animal a2 = new Animal();");

        Animal a2 = new Animal();

        a2.sound();
        a2.eat();

        /*
         Object Created : Animal
         Reference Type : Animal

         Output:
         Animal makes a sound
        Animal is eating
        */


        System.out.println("\n========== SUMMARY ==========");

        System.out.println("""
----------------------------------------------------
Reference      Object        sound() Executes
----------------------------------------------------
Dog            Dog           Dog.sound()
Animal         Dog           Dog.sound()
Animal         Animal        Animal.sound()
----------------------------------------------------
""");

    }

}