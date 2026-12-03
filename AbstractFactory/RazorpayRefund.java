package AbstractFactory;

public class RazorpayRefund implements RefundProcessor {
    @Override
    public void refund(double amount) {
        System.out.println("Razorpay Refund of Rs." + amount);
    }
}
