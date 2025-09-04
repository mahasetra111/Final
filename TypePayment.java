import java.time.Instant;
public class TypePayment {
  class CashPayment extends Payment {
    public CashPayment(int id, double amount, Instant paymentDateTime) {
        super(id, amount, paymentDateTime);
    }
}

class CardPayment extends Payment {
    public CardPayment(int id, double amount, Instant paymentDateTime) {
        super(id, amount, paymentDateTime);
    }
}

class BankPayment extends Payment {
    public BankPayment(int id, double amount, Instant paymentDateTime) {
        super(id, amount, paymentDateTime);
    }

}
}
    
