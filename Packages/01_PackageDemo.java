/*
Theory: Packages provide a namespace for classes and support cleaner modular design.
Why it exists: to organize code and avoid naming conflicts.
Real-world example: a university has different departments for different subjects.
Expected output:
Package name example: JAVA.learning
Imported utility result: 25
Memory explanation: package names do not change object memory; they only organize class loading and access control.
Common mistake: placing everything in the default package.
Best practice: use meaningful package names in real projects.
Interview questions: What is the use of static import?
*/
class MathUtility {
    static int square(int number) {
        return number * number;
    }
}

class PackageDemo {
    public static void main(String[] args) {
        String packageName = "JAVA.learning";
        System.out.println("Package name example: " + packageName);
        System.out.println("Imported utility result: " + MathUtility.square(5));
    }
}