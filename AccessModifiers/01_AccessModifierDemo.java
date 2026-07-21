/*
Theory: Access modifiers define visibility boundaries.
Why it exists: to protect class internals and allow controlled access.
Real-world example: a hospital has public reception info, but patient records stay private.
Expected output:
Public info: Open for all
Default info: Available inside package
Protected info: Available in subclass
Private access checked inside the class
Memory explanation: access control does not change memory layout; it changes which code can read or write the member.
Common mistake: using public fields everywhere.
Best practice: prefer private fields and narrow access.
Interview questions: When should protected be used?
*/
class AccessControlSample {
    public String publicInfo = "Open for all";
    String defaultInfo = "Available inside package";
    protected String protectedInfo = "Available in subclass";
    private String privateInfo = "Available only inside the class";

    void printPrivateInfo() {
        System.out.println("Private access checked inside the class");
        System.out.println(privateInfo);
    }
}

class AccessModifierDemo {
    public static void main(String[] args) {
        AccessControlSample sample = new AccessControlSample();
        System.out.println("Public info: " + sample.publicInfo);
        System.out.println("Default info: " + sample.defaultInfo);
        System.out.println("Protected info: " + sample.protectedInfo);
        sample.printPrivateInfo();
    }
}