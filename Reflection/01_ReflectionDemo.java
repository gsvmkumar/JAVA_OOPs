/*
Theory: Reflection allows runtime inspection of classes and their members.
Why it exists: frameworks use it to create and inspect objects dynamically.
Real-world example: a form builder can inspect a model class and display its fields.
Expected output:
Class name: CustomerProfile
Field count: 2
Constructor count: 1
Memory explanation: reflection reads class metadata; the actual object still lives on the heap if created.
Common mistake: using reflection everywhere instead of normal method calls.
Best practice: reserve reflection for framework-like behavior.
Interview questions: What is Class.forName used for?
*/
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

class CustomerProfile {
    private final int id;
    private final String name;

    CustomerProfile(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class ReflectionDemo {
    public static void main(String[] args) throws Exception {
        Class<CustomerProfile> type = CustomerProfile.class;
        Field[] fields = type.getDeclaredFields();
        Constructor<?>[] constructors = type.getDeclaredConstructors();

        System.out.println("Class name: " + type.getSimpleName());
        System.out.println("Field count: " + fields.length);
        System.out.println("Constructor count: " + constructors.length);
    }
}