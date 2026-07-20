class Animal {

    String name;

    Animal(String name) {
        this.name = name;
    }

    void sound() {
        System.out.println("Animal makes sound");
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "'}";
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Animal))
            return false;

        Animal other = (Animal) obj;

        return this.name.equals(other.name);
    }
}

class Dog extends Animal {

    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " barks");
    }
}

public class ObjectClassDemo {

    public static void main(String[] args) {
        Dog d0 = new Dog();
        Dog d1 = new Dog("Tommy");
        Dog d2 = new Dog("Tommy");
        Dog d3 = d1;

        System.out.println("===== getClass() =====");
        System.out.println(d1.getClass());

        System.out.println();

        System.out.println("===== toString() =====");
        System.out.println(d1);

        System.out.println();

        System.out.println("===== equals() =====");
        System.out.println(d1.equals(d2));
        System.out.println(d1.equals(d3));

        System.out.println();

        System.out.println("===== hashCode() =====");
        System.out.println(d1.hashCode());
        System.out.println(d2.hashCode());

        System.out.println();

        System.out.println("===== instanceof =====");
        System.out.println(d1 instanceof Dog);
        System.out.println(d1 instanceof Animal);
        System.out.println(d1 instanceof Object);
    }
}