class PayrollEmployee {
    private final String name;
    private final double baseSalary;

    PayrollEmployee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double annualSalary() {
        return baseSalary * 12;
    }
}

class EmployeePayrollDemo {
    public static void main(String[] args) {
        PayrollEmployee employee = new PayrollEmployee("Kabir", 60000);
        System.out.println("Annual salary: " + employee.annualSalary());
    }
}