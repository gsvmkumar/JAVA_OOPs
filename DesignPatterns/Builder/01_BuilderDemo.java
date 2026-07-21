/*
Theory: Builder helps create objects with many optional fields.
Why it exists: to improve readability and validation.
Real-world example: building an employee profile with optional phone and department.
Expected output:
Employee profile: Maya | HR | 95000.0
Memory explanation: the builder is a temporary helper object; the final employee is the real heap object.
Common mistake: making a builder for a class with two fields only.
Best practice: validate before build.
Interview questions: Why use a builder for immutable objects?
*/
class EmployeeProfile {
    private final String name;
    private final String department;
    private final double salary;

    private EmployeeProfile(Builder builder) {
        this.name = builder.name;
        this.department = builder.department;
        this.salary = builder.salary;
    }

    static class Builder {
        private final String name;
        private String department = "General";
        private double salary;

        Builder(String name) {
            this.name = name;
        }

        Builder department(String department) {
            this.department = department;
            return this;
        }

        Builder salary(double salary) {
            this.salary = salary;
            return this;
        }

        EmployeeProfile build() {
            if (salary < 0) {
                throw new IllegalArgumentException("Salary cannot be negative");
            }
            return new EmployeeProfile(this);
        }
    }

    @Override
    public String toString() {
        return name + " | " + department + " | " + salary;
    }
}

class BuilderDemo {
    public static void main(String[] args) {
        EmployeeProfile profile = new EmployeeProfile.Builder("Maya")
            .department("HR")
            .salary(95000)
            .build();

        System.out.println("Employee profile: " + profile);
    }
}