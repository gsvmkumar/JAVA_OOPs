class AddressCopy {
    private String city;

    AddressCopy(String city) {
        this.city = city;
    }

    AddressCopy(AddressCopy other) {
        this.city = other.city;
    }

    @Override
    public String toString() {
        return city;
    }
}

class ObjectClassDeepCopyDemo {
    public static void main(String[] args) {
        AddressCopy first = new AddressCopy("Delhi");
        AddressCopy second = new AddressCopy(first);
        System.out.println(first);
        System.out.println(second);
    }
}