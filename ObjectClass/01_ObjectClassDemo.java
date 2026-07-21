/*
Theory: Object is the root class of every Java class.
Why it exists: to provide common behavior like toString, equals, and hashCode.
Real-world example: employee records compare identity number rather than only visible name.
Expected output:
Employee{id=101, name='Neha'}
true
true
Employee class
Memory explanation: the actual object lives on the heap; equals checks logical content while == checks reference identity.
Common mistake: overriding equals without hashCode.
Best practice: override toString, equals, and hashCode together.
Interview questions: Why is Object the root class? What does getClass() return?
*/
class EmployeeRecord {
    private final int id;
    private final String name;

    EmployeeRecord(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmployeeRecord other)) {
            return false;
        }
        return id == other.id && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return 31 * id + name.hashCode();
    }
}

class ObjectClassDemo {
    public static void main(String[] args) {
        EmployeeRecord first = new EmployeeRecord(101, "Neha");
        EmployeeRecord second = new EmployeeRecord(101, "Neha");

        System.out.println(first);
        System.out.println(first.equals(second));
        System.out.println(first.hashCode() == second.hashCode());
        System.out.println(first.getClass().getSimpleName());
    }
}