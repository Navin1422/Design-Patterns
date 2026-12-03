package AbstractFactory;

public class Main {
    public static void main(String[] args) {
        PaymentProviderFactory razorpayFactory = new RazorpayFactory();
        PaymentProcessor razorpayPayment = razorpayFactory.createPaymentProcessor();
        RefundProcessor razorpayRefund = razorpayFactory.createRefundProcessor();

        razorpayPayment.pay(5000);
        razorpayRefund.refund(1000);

        PaymentProviderFactory stripeFactory = new StripeFactory();
        PaymentProcessor stripePayment = stripeFactory.createPaymentProcessor();
        RefundProcessor stripeRefund = stripeFactory.createRefundProcessor();

        stripePayment.pay(2500);
        stripeRefund.refund(500);
    }
}
