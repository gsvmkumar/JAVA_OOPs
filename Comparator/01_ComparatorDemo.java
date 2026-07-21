/*
Theory: Comparator defines custom ordering outside the class.
Why it exists: to support multiple different sorting rules.
Real-world example: sort employees by name or salary.
Expected output:
Aman -> 42000
Neha -> 51000
Rohit -> 73000
Memory explanation: the comparator is a stateless behavior object; employee objects remain separate heap objects.
Common mistake: writing comparison logic that violates ordering rules.
Best practice: use Comparator.comparing for readable code.
Interview questions: What is custom sorting?
*/
import java.util.Arrays;
import java.util.Comparator;

class EmployeeSort {
    private final String name;
    private final int salary;

    EmployeeSort(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    String getName() {
        return name;
    }

    int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " -> " + salary;
    }
}

class ComparatorDemo {
    public static void main(String[] args) {
        EmployeeSort[] employees = {
            new EmployeeSort("Rohit", 73000),
            new EmployeeSort("Aman", 42000),
            new EmployeeSort("Neha", 51000)
        };

        Arrays.sort(employees, Comparator.comparing(EmployeeSort::getName));
        for (EmployeeSort employee : employees) {
            System.out.println(employee);
        }
    }
}