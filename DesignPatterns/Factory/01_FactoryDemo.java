/*
Theory: Factory hides object creation behind a method.
Why it exists: to decouple the client from concrete classes.
Real-world example: choosing a payment method based on the user's selection.
Expected output:
Processing UPI payment
Processing card payment
Memory explanation: the factory returns heap objects of different concrete types.
Common mistake: using factory when constructors are already simple.
Best practice: use factory when creation logic may change.
Interview questions: Why is factory better than direct instantiation in some cases?
*/
interface PaymentMethod {
    void pay(double amount);
}

class UpiPaymentMethod implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing UPI payment");
    }
}

class CardPaymentMethod implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing card payment");
    }
}

class PaymentFactory {
    static PaymentMethod create(String type) {
        if ("UPI".equalsIgnoreCase(type)) {
            return new UpiPaymentMethod();
        }
        return new CardPaymentMethod();
    }
}

class FactoryDemo {
    public static void main(String[] args) {
        PaymentMethod first = PaymentFactory.create("UPI");
        PaymentMethod second = PaymentFactory.create("CARD");
        first.pay(1000);
        second.pay(2000);
    }
}