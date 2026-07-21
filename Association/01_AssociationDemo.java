/*
Theory: Association means one object can be related to another object without ownership.
Why it exists: it models real-world relationships like teacher and student.
Real-world example: a teacher teaches multiple students, and students can attend different classes.
Expected output:
Teacher: Meena
Student: Arjun
Student: Priya
Boundary case handled: teacher without students.
Memory explanation: teacher holds references to student objects; all objects remain independent on the heap.
Common mistake: treating every relationship as composition.
Best practice: use association when both objects can exist independently.
Interview questions: What is one-to-many association?
*/
class Student {
    private final String name;

    Student(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class Teacher {
    private final String name;
    private final Student[] students;

    Teacher(String name, Student[] students) {
        this.name = name;
        this.students = students;
    }

    void displayClass() {
        System.out.println("Teacher: " + name);
        if (students == null || students.length == 0) {
            System.out.println("No students assigned");
            return;
        }
        for (Student student : students) {
            System.out.println("Student: " + student.getName());
        }
    }
}

class AssociationDemo {
    public static void main(String[] args) {
        Student[] students = { new Student("Arjun"), new Student("Priya") };
        Teacher teacher = new Teacher("Meena", students);
        teacher.displayClass();

        Teacher visitingTeacher = new Teacher("Karan", new Student[0]);
        visitingTeacher.displayClass();
    }
}