/*
Theory: Static members belong to the class rather than to a particular object.
Why it exists: to share common data and utility logic.
Real-world example: a company name is shared by all employees.
Expected output:
Company: Infosys
Employees created: 2
Static block executed
Memory explanation: static fields are associated with the class; instance fields are stored inside each object on the heap.
Common mistake: mutating static state from everywhere.
Best practice: keep static state small and controlled.
Interview questions: Why is main static? What is a static block?
*/
class CompanyProfile {
    static String companyName = "Infosys";
    static int employeeCount;

    static {
        employeeCount = 0;
        System.out.println("Static block executed");
    }

    CompanyProfile() {
        employeeCount++;
    }

    static void displayCompany() {
        System.out.println("Company: " + companyName);
    }
}

class StaticDemo {
    public static void main(String[] args) {
        CompanyProfile.displayCompany();
        new CompanyProfile();
        new CompanyProfile();
        System.out.println("Employees created: " + CompanyProfile.employeeCount);
    }
}