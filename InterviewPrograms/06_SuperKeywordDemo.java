class SuperParent {
    void display() {
        System.out.println("Parent display");
    }
}

class SuperChild extends SuperParent {
    @Override
    void display() {
        super.display();
        System.out.println("Child display");
    }

    public static void main(String[] args) {
        new SuperChild().display();
    }
}