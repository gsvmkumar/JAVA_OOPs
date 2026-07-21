/*
Theory: Inner classes are nested inside another class and can access outer class members.
Why it exists: to keep helper behavior tightly coupled with the owner class.
Real-world example: a university course has a schedule helper that uses course data.
Expected output:
Course: Java OOP
Session: Morning Batch
Memory explanation: the inner class instance keeps a reference to the outer course object.
Common mistake: using non-static inner classes when no outer state is needed.
Best practice: use inner classes only for tight coupling.
Interview questions: Why does a non-static inner class need an outer instance?
*/
class CoursePlan {
    private final String courseName = "Java OOP";

    class Session {
        void printSession() {
            System.out.println("Course: " + courseName);
            System.out.println("Session: Morning Batch");
        }
    }
}

class InnerClassDemo {
    public static void main(String[] args) {
        CoursePlan plan = new CoursePlan();
        CoursePlan.Session session = plan.new Session();
        session.printSession();
    }
}