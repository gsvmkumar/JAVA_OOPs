class StudentProfileApp {
    private final String studentId;
    private String name;

    StudentProfileApp(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    void updateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    @Override
    public String toString() {
        return studentId + " -> " + name;
    }
}

class StudentManagementDemo {
    public static void main(String[] args) {
        StudentProfileApp student = new StudentProfileApp("ST-1", "Dev");
        student.updateName("Devansh");
        System.out.println(student);
    }
}