class AnonymousOrder {
    void place() {
        System.out.println("Order placed");
    }

    public static void main(String[] args) {
        new AnonymousOrder().place();
    }
}