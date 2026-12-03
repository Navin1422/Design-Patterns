package AbstractFactory;

public class StripeFactory extends PaymentProviderFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new StripePayment();
    }

    @Override
    public RefundProcessor createRefundProcessor() {
        return new StripeRefund();
    }
}
