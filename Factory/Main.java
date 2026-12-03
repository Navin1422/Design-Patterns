package Factory;

public class Main {
    public static void main(String[] args) {
        PaymentFactory upiPayment = new UPIPaymentFactory();
        PaymentFactory cardPayment = new CardPaymentFactory();

        upiPayment.processPayment(5000);
        cardPayment.processPayment(1000);
    }
}
