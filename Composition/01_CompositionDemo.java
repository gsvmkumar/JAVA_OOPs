/*
Theory: Composition models strong ownership.
Why it exists: the parent controls the lifecycle of the child object.
Real-world example: a car has an engine that exists as part of the car model.
Expected output:
Car model: Sedan
Engine start: 1500cc engine started
Memory explanation: the Engine object is created inside the Car object and is part of its lifecycle.
Common mistake: sharing a composed object across unrelated parents.
Best practice: create and hide dependent objects inside the owner.
Interview questions: Why is composition stronger than aggregation?
*/
class Engine {
    private final int capacityCc;

    Engine(int capacityCc) {
        this.capacityCc = capacityCc;
    }

    void start() {
        System.out.println("1500cc engine started");
    }
}

class Car {
    private final String model;
    private final Engine engine;

    Car(String model) {
        this.model = model;
        this.engine = new Engine(1500);
    }

    void startCar() {
        System.out.println("Car model: " + model);
        engine.start();
    }
}

class CompositionDemo {
    public static void main(String[] args) {
        Car car = new Car("Sedan");
        car.startCar();
    }
}