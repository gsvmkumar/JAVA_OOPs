class BillingSystem {
    static class TaxCalculator {
        static double tax(double amount) {
            return amount * 0.18;
        }
    }

    public static void main(String[] args) {
        System.out.println(TaxCalculator.tax(1000));
    }
}