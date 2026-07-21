class ObjectReferenceDemo {
    public static void main(String[] args) {
        StringBuilder first = new StringBuilder("Java");
        StringBuilder second = first;
        second.append(" OOP");

        System.out.println(first);
        System.out.println(first == second);
    }
}