package AbstractFactory;

public class StripeRefund implements RefundProcessor {
    @Override
    public void refund(double amount) {
        System.out.println("Stripe Refund of Rs." + amount);
    }
}
