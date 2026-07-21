/*
Theory: Exception handling lets the program respond to runtime errors cleanly.
Why it exists: to separate normal logic from failure logic.
Real-world example: withdrawing more money than the balance should show a controlled error.
Expected output:
Transaction successful: 7000.0
Transaction failed: Insufficient balance
Memory explanation: the exception object is created on the heap; the JVM unwinds the stack to find a handler.
Common mistake: catching Exception and ignoring the cause.
Best practice: throw specific exceptions with clear messages.
Interview questions: What is try-with-resources used for?
*/
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class Wallet {
    private double balance = 10000;

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance -= amount;
    }

    double getBalance() {
        return balance;
    }
}

class ExceptionHandlingDemo {
    public static void main(String[] args) {
        Wallet wallet = new Wallet();
        try {
            wallet.withdraw(3000);
            System.out.println("Transaction successful: " + wallet.getBalance());
            wallet.withdraw(9000);
        } catch (InsufficientBalanceException exception) {
            System.out.println("Transaction failed: " + exception.getMessage());
        }
    }
}