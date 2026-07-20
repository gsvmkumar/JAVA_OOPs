class Animal {

    protected String name = "Animal";

    protected void sound() {
        System.out.println("Animal makes sound");
    }

    private void sleep() {
        System.out.println("Animal sleeps");
    }

    public void show() {

        System.out.println("Inside Animal");

        sound();
        sleep();
    }
}

class Dog extends Animal {

    void display() {

        System.out.println("Accessing protected variable");
        System.out.println(name);

        System.out.println();

        System.out.println("Accessing protected method");
        sound();

        // sleep();    // ❌ Compile Error
    }
}

public class ProtectedKeyword {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.display();

        System.out.println();

        System.out.println("Access through object");

        System.out.println(d.name);

        d.sound();

        d.show();
    }
}