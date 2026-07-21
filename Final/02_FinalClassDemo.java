final class ImmutableCity {
    private final String name;

    ImmutableCity(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class FinalClassDemo {
    public static void main(String[] args) {
        ImmutableCity city = new ImmutableCity("Pune");
        System.out.println(city.getName());
    }
}