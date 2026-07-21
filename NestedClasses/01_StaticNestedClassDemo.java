class OuterUtility {
    static class Formatter {
        String format(String value) {
            return "[" + value + "]";
        }
    }

    public static void main(String[] args) {
        Formatter formatter = new Formatter();
        System.out.println(formatter.format("Java"));
    }
}