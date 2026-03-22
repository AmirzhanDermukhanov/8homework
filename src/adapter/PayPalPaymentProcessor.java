package adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {

    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal арқылы төлем өтті: " + amount);
    }
}