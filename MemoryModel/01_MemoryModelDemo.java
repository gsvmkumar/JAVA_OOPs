/*
Theory: Java uses stack, heap, and class metadata areas to manage execution and objects.
Why it exists: to separate method execution, object storage, and class information.
Real-world example: a restaurant has a counter for active orders, storage for ingredients, and a menu catalog.
Expected output:
Name stored in stack reference: Ananya
City in heap object: Pune
String pool example: Java
Memory explanation: the reference variable lives in the stack frame; the Person object lives on the heap; class metadata is stored separately.
Common mistake: treating the reference as the object.
Best practice: understand object lifetime before optimizing memory.
Interview questions: Where do local variables and objects live?
*/
class PersonProfile {
    String name;

    PersonProfile(String name) {
        this.name = name;
    }
}

class MemoryModelDemo {
    public static void main(String[] args) {
        String label = "Java";
        PersonProfile profile = new PersonProfile("Ananya");
        String city = new String("Pune");

        System.out.println("Name stored in stack reference: " + profile.name);
        System.out.println("City in heap object: " + city);
        System.out.println("String pool example: " + label);
    }
}