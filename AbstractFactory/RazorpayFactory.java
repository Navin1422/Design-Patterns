package AbstractFactory;

public class RazorpayFactory extends PaymentProviderFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new RazorpayPayment();
    }

    @Override
    public RefundProcessor createRefundProcessor() {
        return new RazorpayRefund();
    }
}
