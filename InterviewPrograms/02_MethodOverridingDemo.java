class ParentPrinter {
    void print() {
        System.out.println("Parent printer");
    }
}

class ChildPrinter extends ParentPrinter {
    @Override
    void print() {
        System.out.println("Child printer");
    }
}

class MethodOverridingInterviewDemo {
    public static void main(String[] args) {
        ParentPrinter printer = new ChildPrinter();
        printer.print();
    }
}