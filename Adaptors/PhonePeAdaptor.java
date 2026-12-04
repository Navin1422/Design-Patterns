package Adaptors;

public class PhonePeAdaptor implements Payment {
    private final PhonePe phonePe;

    public PhonePeAdaptor() {
        this(new PhonePe());
    }

    public PhonePeAdaptor(PhonePe phonePe) {
        if (phonePe == null) {
            throw new IllegalArgumentException("PhonePe instance must not be null");
        }
        this.phonePe = phonePe;
    }

    @Override
    public void pay(double amount) {
        phonePe.processPayment(amount);
    }
}
