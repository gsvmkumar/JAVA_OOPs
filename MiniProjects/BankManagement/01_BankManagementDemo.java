class BankAccountBase {
    private final String accountNumber;
    private double balance;

    BankAccountBase(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient balance");
        }
        balance -= amount;
    }

    double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccountBase {
    SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }
}

class BankManagementDemo {
    public static void main(String[] args) throws Exception {
        BankAccountBase account = new SavingsAccount("SB-1001", 5000);
        account.deposit(2000);
        account.withdraw(1500);
        System.out.println("Bank balance: " + account.getBalance());
    }
}