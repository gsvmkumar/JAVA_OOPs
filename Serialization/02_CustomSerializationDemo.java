import java.io.Serializable;

class PaymentInfo implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String accountNumber;
    private transient String cvv;

    PaymentInfo(String accountNumber, String cvv) {
        this.accountNumber = accountNumber;
        this.cvv = cvv;
    }
}