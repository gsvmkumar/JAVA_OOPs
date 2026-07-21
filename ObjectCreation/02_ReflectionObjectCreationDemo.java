class ReflectionObjectCreationDemo {
    private ReflectionObjectCreationDemo() {
    }

    public static void main(String[] args) throws Exception {
        ReflectionObjectCreationDemo demo = ReflectionObjectCreationDemo.class.getDeclaredConstructor().newInstance();
        System.out.println(demo.getClass().getSimpleName());
    }
}