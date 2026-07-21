/*
Theory: A record is a compact data carrier for immutable-style objects.
Why it exists: to reduce boilerplate for simple value objects.
Real-world example: a flight booking stores passenger details and seat information.
Expected output:
Booking[bookingId=B-101, passengerName=Kabir, seatNumber=12A]
True equality check: true
Memory explanation: record components are final state stored inside the heap object.
Common mistake: using records for objects that need complex mutable behavior.
Best practice: use records for DTOs and values.
Interview questions: Why are records concise?
*/
record Booking(String bookingId, String passengerName, String seatNumber) {
    Booking {
        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("Booking id cannot be blank");
        }
    }

    String displaySummary() {
        return bookingId + " -> " + passengerName + " / " + seatNumber;
    }
}

class RecordDemo {
    public static void main(String[] args) {
        Booking booking = new Booking("B-101", "Kabir", "12A");
        Booking duplicate = new Booking("B-101", "Kabir", "12A");

        System.out.println(booking);
        System.out.println("True equality check: " + booking.equals(duplicate));
    }
}