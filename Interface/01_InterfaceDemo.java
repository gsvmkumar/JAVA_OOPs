/*
Theory: An interface defines a contract that multiple classes can follow.
Why it exists: to support multiple inheritance of type and loose coupling.
Real-world example: a notification service can send alerts through email or SMS.
Expected output:
Sending email to student@example.com
Sending SMS to 9876543210
Common channel: email
Rejected invalid notification: Email address cannot be empty
Memory explanation: interface methods are resolved at runtime; concrete notification objects are stored on the heap.
Common mistake: forcing state into the interface.
Best practice: keep the contract small and role-based.
Interview questions: Can an interface have static methods? What is multiple inheritance in Java?
*/
interface NotificationChannel {
    void send(String message);

    default String channelName() {
        return "common channel";
    }

    static boolean isValidMessage(String message) {
        return message != null && !message.isBlank();
    }
}

class EmailNotification implements NotificationChannel {
    private final String emailAddress;

    EmailNotification(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void send(String message) {
        if (emailAddress == null || emailAddress.isBlank()) {
            throw new IllegalArgumentException("Email address cannot be empty");
        }
        if (!NotificationChannel.isValidMessage(message)) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
        System.out.println("Sending email to " + emailAddress + ": " + message);
    }
}

class SmsNotification implements NotificationChannel {
    private final String mobileNumber;

    SmsNotification(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    @Override
    public void send(String message) {
        if (mobileNumber == null || mobileNumber.isBlank()) {
            throw new IllegalArgumentException("Mobile number cannot be empty");
        }
        if (!NotificationChannel.isValidMessage(message)) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
        System.out.println("Sending SMS to " + mobileNumber + ": " + message);
    }
}

class InterfaceDemo {
    public static void main(String[] args) {
        NotificationChannel email = new EmailNotification("student@example.com");
        NotificationChannel sms = new SmsNotification("9876543210");

        email.send("Your placement interview is tomorrow.");
        sms.send("Your interview call is scheduled.");
        System.out.println("Common channel: " + email.channelName());

        try {
            new EmailNotification("").send("Hello");
        } catch (IllegalArgumentException exception) {
            System.out.println("Rejected invalid notification: " + exception.getMessage());
        }
    }
}