import decorator.*;
import adapter.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== DECORATOR ===");

        Beverage order1 = new Espresso();
        order1 = new Milk(order1);
        order1 = new Sugar(order1);

        System.out.println("Тапсырыс 1: " + order1.getDescription());
        System.out.println("Бағасы: " + order1.cost());
        System.out.println();

        Beverage order2 = new Tea();
        order2 = new Sugar(order2);

        System.out.println("Тапсырыс 2: " + order2.getDescription());
        System.out.println("Бағасы: " + order2.cost());
        System.out.println();

        System.out.println("=== ADAPTER ===");

        IPaymentProcessor payPal = new PayPalPaymentProcessor();
        payPal.processPayment(2500);

        IPaymentProcessor stripe = new StripePaymentAdapter(new StripePaymentService());
        stripe.processPayment(3200);
    }
}