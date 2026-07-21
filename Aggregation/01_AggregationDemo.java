/*
Theory: Aggregation is a weak HAS-A relationship.
Why it exists: it keeps object lifecycles independent.
Real-world example: a department has employees, but employees can exist outside the department too.
Expected output:
Department: Engineering
Employee: Riya
Employee: Nitin
Memory explanation: department keeps references to employee objects; employees are independent heap objects.
Common mistake: deleting employees when department object becomes unreachable.
Best practice: use aggregation when reuse is required.
Interview questions: Why is aggregation called weak ownership?
*/
class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class Department {
    private final String name;
    private final Employee[] employees;

    Department(String name, Employee[] employees) {
        this.name = name;
        this.employees = employees;
    }

    void displayDepartment() {
        System.out.println("Department: " + name);
        for (Employee employee : employees) {
            System.out.println("Employee: " + employee.getName());
        }
    }
}

class AggregationDemo {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Riya");
        Employee employee2 = new Employee("Nitin");
        Department department = new Department("Engineering", new Employee[] { employee1, employee2 });
        department.displayDepartment();
    }
}