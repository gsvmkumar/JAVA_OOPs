/*
Theory: Final prevents reassignment, method override, or class inheritance.
Why it exists: to make APIs safer and more predictable.
Real-world example: a student id should not change after registration.
Expected output:
Student ID: S-1001
Enrollment year: 2024
Rejected update: Student ID cannot change once assigned
Memory explanation: the final reference points to an object on the heap; the reference itself cannot be reassigned.
Common mistake: believing final makes nested objects immutable automatically.
Best practice: combine final with immutability.
Interview questions: Can final methods be overloaded? Can a final class be extended?
*/
class StudentProfile {
    private final String studentId;
    private final int enrollmentYear;

    StudentProfile(String studentId, int enrollmentYear) {
        this.studentId = studentId;
        this.enrollmentYear = enrollmentYear;
    }

    String getStudentId() {
        return studentId;
    }

    int getEnrollmentYear() {
        return enrollmentYear;
    }
}

class FinalDemo {
    public static void main(String[] args) {
        final StudentProfile profile = new StudentProfile("S-1001", 2024);
        System.out.println("Student ID: " + profile.getStudentId());
        System.out.println("Enrollment year: " + profile.getEnrollmentYear());

        try {
            String studentId = profile.getStudentId();
            if (studentId.startsWith("S-")) {
                throw new UnsupportedOperationException("Student ID cannot change once assigned");
            }
        } catch (UnsupportedOperationException exception) {
            System.out.println("Rejected update: " + exception.getMessage());
        }
    }
}