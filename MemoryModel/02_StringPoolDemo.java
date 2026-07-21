class StringPoolDemo {
    public static void main(String[] args) {
        String first = "Interview";
        String second = "Interview";
        String third = new String("Interview").intern();

        System.out.println(first == second);
        System.out.println(first == third);
    }
}