/*
Theory: A functional interface contains one abstract method and can be used with lambdas.
Why it exists: to make behavior passing concise and expressive.
Real-world example: a discount calculator changes based on the promotion rule.
Expected output:
Final price: 900.0
Final price with flat discount: 950.0
Memory explanation: the lambda is linked at runtime; the interface itself is just a contract.
Common mistake: adding more than one abstract method.
Best practice: use clear names for the single responsibility.
Interview questions: What makes an interface functional?
*/
@FunctionalInterface
interface DiscountStrategy {
    double apply(double originalPrice);
}

class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        DiscountStrategy percentageDiscount = price -> price * 0.90;
        DiscountStrategy flatDiscount = price -> price - 50;

        System.out.println("Final price: " + percentageDiscount.apply(1000));
        System.out.println("Final price with flat discount: " + flatDiscount.apply(1000));
    }
}