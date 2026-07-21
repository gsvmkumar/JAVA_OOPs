class OutputPredictionDemo {
    static {
        System.out.println("Static block");
    }

    OutputPredictionDemo() {
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        new OutputPredictionDemo();
    }
}