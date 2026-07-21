/*
Theory: Enum defines a fixed set of constants with optional fields and methods.
Why it exists: to model controlled states safely.
Real-world example: an order moves through new, packed, and shipped states.
Expected output:
Order status: PAID
Status code: 2
Allowed in shipping workflow: true
Memory explanation: enum constants are created once and shared as singletons.
Common mistake: using string literals for states.
Best practice: use enums for all fixed life-cycle statuses.
Interview questions: Can enum have a constructor?
*/
enum OrderStatus {
    NEW(1),
    PAID(2),
    SHIPPED(3),
    DELIVERED(4);

    private final int code;

    OrderStatus(int code) {
        this.code = code;
    }

    int getCode() {
        return code;
    }
}

class EnumDemo {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.PAID;
        System.out.println("Order status: " + status);
        System.out.println("Status code: " + status.getCode());
        System.out.println("Allowed in shipping workflow: " + (status == OrderStatus.PAID || status == OrderStatus.SHIPPED));
    }
}