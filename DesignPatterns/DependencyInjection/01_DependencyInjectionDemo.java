/*
Theory: Dependency injection passes required objects from outside.
Why it exists: to reduce coupling and improve testability.
Real-world example: a service gets a repository instead of creating one directly.
Expected output:
Saving order: ORD-1001
Memory explanation: the service holds a reference to an externally created dependency.
Common mistake: instantiating dependencies inside the service class.
Best practice: inject the interface through the constructor.
Interview questions: Why is DI helpful in unit testing?
*/
interface OrderRepository {
    void save(String orderId);
}

class InMemoryOrderRepository implements OrderRepository {
    @Override
    public void save(String orderId) {
        System.out.println("Saving order: " + orderId);
    }
}

class OrderService {
    private final OrderRepository repository;

    OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    void placeOrder(String orderId) {
        repository.save(orderId);
    }
}

class DependencyInjectionDemo {
    public static void main(String[] args) {
        OrderService service = new OrderService(new InMemoryOrderRepository());
        service.placeOrder("ORD-1001");
    }
}