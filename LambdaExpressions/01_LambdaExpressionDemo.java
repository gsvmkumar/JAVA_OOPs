/*
Theory: Lambda expressions provide a short way to implement a functional interface.
Why it exists: to reduce boilerplate in behavior passing.
Real-world example: sorting employees by salary.
Expected output:
Sorted salary: 45000
Sorted salary: 55000
Sorted salary: 72000
Memory explanation: lambdas are linked at runtime and behave like compact implementations of functional interfaces.
Common mistake: packing too much logic into a lambda.
Best practice: use lambdas for small, single-purpose behavior.
Interview questions: Why are lambdas tied to functional interfaces?
*/
import java.util.Arrays;

class EmployeeSalaryDemo {
    private final String name;
    private final int salary;

    EmployeeSalaryDemo(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    int getSalary() {
        return salary;
    }
}

class LambdaExpressionDemo {
    public static void main(String[] args) {
        EmployeeSalaryDemo[] employees = {
            new EmployeeSalaryDemo("Ravi", 55000),
            new EmployeeSalaryDemo("Sana", 45000),
            new EmployeeSalaryDemo("Deepak", 72000)
        };

        Arrays.sort(employees, (first, second) -> Integer.compare(first.getSalary(), second.getSalary()));

        for (EmployeeSalaryDemo employee : employees) {
            System.out.println("Sorted salary: " + employee.getSalary());
        }
    }
}