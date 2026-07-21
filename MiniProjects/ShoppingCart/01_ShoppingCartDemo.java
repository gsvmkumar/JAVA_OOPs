import java.util.ArrayList;
import java.util.List;

class CartItem {
    private final String name;
    private final double price;

    CartItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    double getPrice() {
        return price;
    }
}

class ShoppingCartDemo {
    public static void main(String[] args) {
        List<CartItem> items = new ArrayList<>();
        items.add(new CartItem("Laptop", 55000));
        items.add(new CartItem("Mouse", 800));

        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        System.out.println("Cart total: " + total);
    }
}