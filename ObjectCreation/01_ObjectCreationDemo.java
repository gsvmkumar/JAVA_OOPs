/*
Theory: Objects can be created in multiple ways, not just using new.
Why it exists: different frameworks need different creation strategies.
Real-world example: a customer profile can be created manually or by a factory.
Expected output:
Created using new: Customer{1, 'Rohit'}
Created using factory: Customer{2, 'Meera'}
Boundary case: invalid id rejected by factory.
Memory explanation: each object is allocated on the heap; references point to the allocated memory.
Common mistake: using reflection when a simple constructor is enough.
Best practice: choose the simplest creation path.
Interview questions: What are the different ways to create objects in Java?
*/
class Customer {
    private final int id;
    private final String name;

    Customer(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("Customer id must be positive");
        }
        this.id = id;
        this.name = name;
    }

    static Customer createPremiumCustomer(int id, String name) {
        return new Customer(id, name);
    }

    @Override
    public String toString() {
        return "Customer{" + id + ", '" + name + "'}";
    }
}

class ObjectCreationDemo {
    public static void main(String[] args) {
        Customer direct = new Customer(1, "Rohit");
        Customer factoryCreated = Customer.createPremiumCustomer(2, "Meera");

        System.out.println("Created using new: " + direct);
        System.out.println("Created using factory: " + factoryCreated);

        try {
            new Customer(0, "Invalid");
        } catch (IllegalArgumentException exception) {
            System.out.println("Boundary case: " + exception.getMessage());
        }
    }
}