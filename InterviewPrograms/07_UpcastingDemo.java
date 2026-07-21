class UpcastAnimal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class UpcastDog extends UpcastAnimal {
    @Override
    void sound() {
        System.out.println("Dog sound");
    }
}

class UpcastingInterviewDemo {
    public static void main(String[] args) {
        UpcastAnimal animal = new UpcastDog();
        animal.sound();
    }
}