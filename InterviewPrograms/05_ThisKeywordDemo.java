class ThisKeywordDemo {
    private final String name;

    ThisKeywordDemo(String name) {
        this.name = name;
    }

    void show() {
        System.out.println(this.name);
    }

    public static void main(String[] args) {
        new ThisKeywordDemo("Placement Prep").show();
    }
}