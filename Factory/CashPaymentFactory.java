package Factory;

public class CashPaymentFactory extends PaymentFactory {
    @Override
    public Payment createPayment() {
        return new CashPayment();
    }
}
