/*
Theory: Comparable defines the natural ordering of a class.
Why it exists: to let objects sort themselves in a default order.
Real-world example: sorting students by marks.
Expected output:
Alice -> 91
Bharat -> 85
Chitra -> 72
Memory explanation: compareTo reads object state; it does not modify the object.
Common mistake: making compareTo inconsistent with equals.
Best practice: keep natural ordering intuitive.
Interview questions: Why implement Comparable?
*/
import java.util.Arrays;

class StudentRank implements Comparable<StudentRank> {
    private final String name;
    private final int marks;

    StudentRank(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(StudentRank other) {
        return Integer.compare(other.marks, this.marks);
    }

    @Override
    public String toString() {
        return name + " -> " + marks;
    }
}

class ComparableDemo {
    public static void main(String[] args) {
        StudentRank[] students = {
            new StudentRank("Bharat", 85),
            new StudentRank("Alice", 91),
            new StudentRank("Chitra", 72)
        };

        Arrays.sort(students);
        for (StudentRank student : students) {
            System.out.println(student);
        }
    }
}