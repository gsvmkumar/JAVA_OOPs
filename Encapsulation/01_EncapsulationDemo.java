/*
Theory: Encapsulation keeps fields private and exposes controlled access through methods.
Why it exists: to prevent invalid direct state changes.
Real-world example: a bank account balance can be changed only through deposit or withdraw.
Expected output:
Valid balance: 5000.0
After deposit: 6500.0
Rejected invalid balance: Balance cannot be negative
Memory explanation: balance is stored inside the object on the heap; method calls read and update it through controlled access.
Common mistake: making fields public and skipping validation.
Best practice: validate inside constructor and mutators.
Interview questions: Why is encapsulation important? Why are fields private?
*/
class BankAccount {
    private String accountHolder;
    private double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        setBalance(balance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }
}

class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Asha", 5000);
        System.out.println("Valid balance: " + account.getBalance());

        account.deposit(1500);
        System.out.println("After deposit: " + account.getBalance());

        try {
            account.setBalance(-100);
        } catch (IllegalArgumentException exception) {
            System.out.println("Rejected invalid balance: " + exception.getMessage());
        }
    }
}