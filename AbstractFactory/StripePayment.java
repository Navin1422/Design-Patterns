package AbstractFactory;

public class StripePayment implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Stripe Payment of Rs." + amount);
    }
}
