    import java.time.Instant;
;

// les status
enum EtatFrais {
    NULL, IN_PROGRESS, PAID, LATE, OVERPAID
}
// class mere de payement
abstract class Payment {
    private int id;
    private double amount;
    private Instant paymentDateTime;

    public Payment(int id, double amount, Instant paymentDateTime) {
        this.id = id;
        this.amount = amount;
        this.paymentDateTime = paymentDateTime;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public Instant getPaymentDateTime() {
        return paymentDateTime;
    }
}
