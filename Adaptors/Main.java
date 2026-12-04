package Adaptors;

public class Main {
    public static void main(String[] args) {
        Payment googlePay = new GooglePayAdaptor();
        Payment phonePe = new PhonePeAdaptor();
        Payment paytm = new PaytmAdaptor();

        googlePay.pay(1500);
        phonePe.pay(750);
        paytm.pay(500);
    }
}
