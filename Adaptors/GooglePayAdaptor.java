package Adaptors;

public class GooglePayAdaptor implements Payment {
    private final GooglePay googlePay;

    public GooglePayAdaptor() {
        this(new GooglePay());
    }

    public GooglePayAdaptor(GooglePay googlePay) {
        if (googlePay == null) {
            throw new IllegalArgumentException("GooglePay instance must not be null");
        }
        this.googlePay = googlePay;
    }

    @Override
    public void pay(double amount) {
        googlePay.processPayment(amount);
    }
}
