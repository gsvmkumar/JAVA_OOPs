// File Name : ConstructorChaining.java

class Animal {

    Animal() {
        System.out.println("Animal Default Constructor");
    }

    Animal(String name) {
        System.out.println("Animal Parameterized Constructor : " + name);
    }

    void eat() {
        System.out.println("Animal Eating");
    }

}

class Dog extends Animal {

    Dog() {

        // Java automatically inserts:
        // super();

        System.out.println("Dog Default Constructor");
    }

    Dog(String breed) {

        // Explicit call to Parent Constructor
        // super("Tommy");

        System.out.println("Dog Parameterized Constructor : " + breed);
    }

}

public class ConstructorChaining {

    public static void main(String[] args) {

        System.out.println("========== CASE 1 ==========");
        System.out.println("Dog d1 = new Dog();\n");

        Dog d1 = new Dog();

        /*
            Constructor Execution

            Object()

                 ↓

            Animal()

                 ↓

            Dog()
        */

        System.out.println("\n=============================\n");

        System.out.println("========== CASE 2 ==========");
        System.out.println("Dog d2 = new Dog(\"Labrador\");\n");

        Dog d2 = new Dog("Labrador");

        /*
            Constructor Execution

            Object()

                 ↓

            Animal(String)

                 ↓

            Dog(String)
        */

        System.out.println("\n=============================\n");

        System.out.println("========== CASE 3 ==========");
        System.out.println("Animal a = new Dog();\n");

        Animal a = new Dog();

        /*
            IMPORTANT

            Although reference type is Animal,

            Object Created = Dog

            Constructors Called

            Object()

                ↓

            Animal()

                ↓

            Dog()

        */

        System.out.println("\n=============================\n");

        System.out.println("========== SUMMARY ==========");

        System.out.println("""

Constructors are NOT inherited.

Parent constructor executes FIRST.

Child constructor executes SECOND.

Every constructor has an implicit

        super();

unless another constructor is called explicitly.

Constructor execution always moves

Object
   ↓
Parent
   ↓
Child

""");

    }

}