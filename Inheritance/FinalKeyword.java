class Animal {

    final String TYPE = "Mammal";

    final void display() {
        System.out.println("Animal Display");
    }
}

// Uncomment this class to see compile error
// final class Vehicle {
// }
//
// class Car extends Vehicle { }     // ❌ Cannot inherit final class

class Dog extends Animal {

    // Uncomment to see compile error
    // void display() {
    //     System.out.println("Dog Display");
    // }

    void show() {

        System.out.println("Type : " + TYPE);

        // TYPE = "Bird";     // ❌ Cannot modify final variable

        display();
    }
}

public class FinalKeyword {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.show();

        System.out.println();

        System.out.println("===== Final Reference =====");

        final Dog dog = new Dog();

        dog.show();

        // dog = new Dog();      // ❌ Cannot assign again
    }
}