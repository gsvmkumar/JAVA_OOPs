// File Name : ReferenceTypes.java

class Animal {

    void eat() {
        System.out.println("Animal is Eating");
    }

    void sleep() {
        System.out.println("Animal is Sleeping");
    }

}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is Barking");
    }

    void run() {
        System.out.println("Dog is Running");
    }

}

public class ReferenceTypes {

    public static void main(String[] args) {

        System.out.println("========== CASE 1 ==========");
        System.out.println("Dog d = new Dog();");

        Dog d = new Dog();

        d.eat();      // inherited
        d.sleep();    // inherited
        d.bark();     // own method
        d.run();      // own method

        /*
         Object Created  : Dog
         Reference Type  : Dog

         Accessible:
         eat()
         sleep()
         bark()
         run()
        */


        System.out.println("\n========== CASE 2 ==========");
        System.out.println("Animal a = new Dog();");

        Animal a = new Dog();

        a.eat();
        a.sleep();

        // a.bark();   // Compile Time Error
        // a.run();    // Compile Time Error

        /*
         Object Created  : Dog
         Reference Type  : Animal

         Accessible:
         eat()
         sleep()

         Not Accessible:
         bark()
         run()

         NOTE:
         Dog object still contains bark() and run().
         The Animal reference simply cannot access them.
        */


        System.out.println("\n========== CASE 3 ==========");
        System.out.println("Animal a2 = new Animal();");

        Animal a2 = new Animal();

        a2.eat();
        a2.sleep();

        // a2.bark();   // Compile Time Error

        /*
         Object Created : Animal
         Reference Type : Animal

         Accessible:
         eat()
         sleep()
        */


        System.out.println("\n========== CASE 4 ==========");
        System.out.println("Dog d2 = new Animal();");

        // Dog d2 = new Animal();

        /*
         Compile Time Error

         Reason:

         Every Dog IS-A Animal

         But

         Every Animal IS NOT a Dog.

         Example:

         Animal
           |
        --------
        |      |
       Dog     Cat

         Animal may be Dog.
         Animal may be Cat.
         Java cannot guarantee that.

         Therefore NOT ALLOWED.
        */


        System.out.println("\n========== SUMMARY ==========");

        System.out.println("""
Reference      Object Created      Allowed?
---------------------------------------------------
Animal         Animal              YES
Dog            Dog                 YES
Animal         Dog                 YES
Dog            Animal              NO
""");

    }

}