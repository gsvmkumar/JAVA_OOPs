interface PrinterTask {
    void print();
}

class AnonymousClassDemo {
    public static void main(String[] args) {
        PrinterTask task = new PrinterTask() {
            @Override
            public void print() {
                System.out.println("Printing via anonymous class");
            }
        };
        task.print();
    }
}