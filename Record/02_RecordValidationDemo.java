record EmployeeCard(String id, String name) {
    EmployeeCard {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id cannot be blank");
        }
    }
}

class RecordValidationDemo {
    public static void main(String[] args) {
        try {
            new EmployeeCard("", "Mohan");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}