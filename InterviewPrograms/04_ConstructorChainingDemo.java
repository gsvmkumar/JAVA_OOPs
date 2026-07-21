class BaseLaptop {
    BaseLaptop() {
        System.out.println("Base laptop ready");
    }
}

class GamingLaptop extends BaseLaptop {
    GamingLaptop() {
        super();
        System.out.println("Gaming laptop configured");
    }

    public static void main(String[] args) {
        new GamingLaptop();
    }
}