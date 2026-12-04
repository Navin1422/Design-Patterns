package Adaptors;

public class PaytmAdaptor implements Payment {
    private final Paytm paytm;

    public PaytmAdaptor() {
        this(new Paytm());
    }

    public PaytmAdaptor(Paytm paytm) {
        if (paytm == null) {
            throw new IllegalArgumentException("Paytm instance must not be null");
        }
        this.paytm = paytm;
    }

    @Override
    public void pay(double amount) {
        paytm.processPayment(amount);
    }
}
