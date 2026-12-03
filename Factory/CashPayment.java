package Factory;

public class CashPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Cash Payment of Rs." + amount);
    }
}
