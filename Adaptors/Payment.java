package Adaptors;

public interface Payment {
    void pay(double amount);    
}

class PaymentGateway {
    public void processPayment(double amount) {
        System.out.println("Payment of Rs." + amount + " completed using "
                + this.getClass().getSimpleName());
    }
}
