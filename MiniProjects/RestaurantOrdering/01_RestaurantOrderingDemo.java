class RestaurantOrder {
    private final String itemName;
    private final double price;

    RestaurantOrder(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    double getPrice() {
        return price;
    }
}

class RestaurantOrderingDemo {
    public static void main(String[] args) {
        RestaurantOrder order = new RestaurantOrder("Pasta", 450);
        System.out.println("Bill amount: " + order.getPrice());
    }
}