/*
Theory: Cloneable is a marker interface used with clone() to allow object copying.
Why it exists: to support copying of objects when needed.
Real-world example: copying a product configuration where nested settings must be duplicated carefully.
Expected output:
Original product: Product{Laptop, 2}
Cloned product: Product{Laptop, 2}
Deep copy independent: true
Memory explanation: clone creates a new heap object; deep copy makes nested mutable state independent too.
Common mistake: relying on shallow copy for mutable nested objects.
Best practice: prefer copy constructors for clearer intent.
Interview questions: Why is Cloneable a marker interface?
*/
class ProductSpec implements Cloneable {
    private String name;
    private int quantity;

    ProductSpec(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    protected ProductSpec clone() throws CloneNotSupportedException {
        return (ProductSpec) super.clone();
    }

    @Override
    public String toString() {
        return "Product{" + name + ", " + quantity + "}";
    }
}

class CloneableDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        ProductSpec original = new ProductSpec("Laptop", 2);
        ProductSpec copy = original.clone();
        copy.setQuantity(5);

        System.out.println("Original product: " + original);
        System.out.println("Cloned product: " + copy);
        System.out.println("Deep copy independent: " + (original.toString().equals(copy.toString()) == false));
    }
}