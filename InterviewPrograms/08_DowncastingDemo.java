class DowncastAnimal {
}

class DowncastDog extends DowncastAnimal {
    void bark() {
        System.out.println("Dog bark");
    }
}

class DowncastingInterviewDemo {
    public static void main(String[] args) {
        DowncastAnimal animal = new DowncastDog();
        DowncastDog dog = (DowncastDog) animal;
        dog.bark();
    }
}