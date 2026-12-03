package AbstractFactory;

public class RazorpayPayment implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Razorpay Payment of Rs." + amount);
    }
}
