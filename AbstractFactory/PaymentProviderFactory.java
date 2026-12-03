package AbstractFactory;

public abstract class PaymentProviderFactory {
    abstract PaymentProcessor createPaymentProcessor();
    abstract RefundProcessor createRefundProcessor();
}
