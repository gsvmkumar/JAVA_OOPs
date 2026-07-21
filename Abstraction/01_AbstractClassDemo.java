/*
Theory: Abstraction exposes a contract through abstract methods while hiding implementation details.
Why it exists: to define common behavior for multiple concrete classes.
Real-world example: payment methods share pay() but use different internal logic.
Expected output:
Processing card payment of 2500.0
Processing UPI payment of 800.0
Rejected invalid payment: Payment amount must be positive
Memory explanation: the Payment object itself is heap memory; the abstract type only exists as class metadata.
Common mistake: instantiating an abstract class or putting too much code in the abstract layer.
Best practice: keep the abstract API small and meaningful.
Interview questions: Why can abstract classes have constructors? What is dynamic binding?
*/
abstract class Payment {
    private final String paymentId;

    Payment(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void printReceipt(double amount) {
        System.out.println("Receipt generated for paymentId=" + paymentId + ", amount=" + amount);
    }

    public abstract void pay(double amount);
}

class CardPayment extends Payment {
    CardPayment(String paymentId) {
        super(paymentId);
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        System.out.println("Processing card payment of " + amount);
    }
}

class UpiPayment extends Payment {
    UpiPayment(String paymentId) {
        super(paymentId);
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        System.out.println("Processing UPI payment of " + amount);
    }
}

class AbstractClassDemo {
    public static void main(String[] args) {
        Payment cardPayment = new CardPayment("PAY-101");
        Payment upiPayment = new UpiPayment("PAY-102");

        cardPayment.pay(2500);
        upiPayment.pay(800);

        try {
            cardPayment.pay(0);
        } catch (IllegalArgumentException exception) {
            System.out.println("Rejected invalid payment: " + exception.getMessage());
        }
    }
}