/*
Theory: Strategy swaps algorithms at runtime.
Why it exists: to avoid large conditional blocks.
Real-world example: different shipping costs based on shipping speed.
Expected output:
Standard shipping: 100.0
Express shipping: 250.0
Memory explanation: the strategy object is a small behavior object; the order object holds a reference to it.
Common mistake: stuffing strategy logic into one big class.
Best practice: keep each algorithm isolated.
Interview questions: Why is strategy useful?
*/
interface ShippingStrategy {
    double calculate(double basePrice);
}

class StandardShipping implements ShippingStrategy {
    @Override
    public double calculate(double basePrice) {
        return basePrice + 100;
    }
}

class ExpressShipping implements ShippingStrategy {
    @Override
    public double calculate(double basePrice) {
        return basePrice + 250;
    }
}

class ShippingOrder {
    private ShippingStrategy strategy;

    ShippingOrder(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    double checkout(double basePrice) {
        return strategy.calculate(basePrice);
    }
}

class StrategyDemo {
    public static void main(String[] args) {
        ShippingOrder standardOrder = new ShippingOrder(new StandardShipping());
        ShippingOrder expressOrder = new ShippingOrder(new ExpressShipping());

        System.out.println("Standard shipping: " + standardOrder.checkout(1000));
        System.out.println("Express shipping: " + expressOrder.checkout(1000));
    }
}