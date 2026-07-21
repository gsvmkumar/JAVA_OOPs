class VehicleRentalApp {
    private final String vehicleType;
    private final int rentalDays;

    VehicleRentalApp(String vehicleType, int rentalDays) {
        this.vehicleType = vehicleType;
        this.rentalDays = rentalDays;
    }

    int totalCost() {
        return "Car".equalsIgnoreCase(vehicleType) ? rentalDays * 2000 : rentalDays * 1200;
    }
}

class VehicleRentalDemo {
    public static void main(String[] args) {
        VehicleRentalApp rental = new VehicleRentalApp("Car", 3);
        System.out.println("Rental total: " + rental.totalCost());
    }
}