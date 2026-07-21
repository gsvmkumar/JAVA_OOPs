class WrapperAndStringDemo {
    public static void main(String[] args) {
        Integer first = 100;
        Integer second = 100;
        String text = "Java";
        String sameText = new String("Java");

        System.out.println(first == second);
        System.out.println(text == sameText);
        System.out.println(text.equals(sameText));
    }
}