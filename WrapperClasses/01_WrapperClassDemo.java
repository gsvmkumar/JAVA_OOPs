/*
Theory: Wrapper classes convert primitives into objects.
Why it exists: collections and APIs often require objects rather than primitives.
Real-world example: a payment amount can be treated as a primitive or as a reusable numeric object.
Expected output:
Parsed amount: 2500
Autoboxed amount: 2500
Comparison using equals: true
Integer cache identity check: true
Memory explanation: wrapper instances are heap objects; cached wrappers may reuse the same object.
Common mistake: comparing wrappers with == instead of equals.
Best practice: use primitives unless object behavior is needed.
Interview questions: What is Integer cache? What happens during unboxing?
*/
class WrapperClassDemo {
    public static void main(String[] args) {
        int amount = Integer.parseInt("2500");
        Integer autoboxedAmount = amount;
        Integer cachedA = Integer.valueOf(100);
        Integer cachedB = Integer.valueOf(100);

        System.out.println("Parsed amount: " + amount);
        System.out.println("Autoboxed amount: " + autoboxedAmount);
        System.out.println("Comparison using equals: " + autoboxedAmount.equals(2500));
        System.out.println("Integer cache identity check: " + (cachedA == cachedB));
    }
}