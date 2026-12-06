package ocp;

public class PaymentHandler {

    public static void main(String[] args) {

        Checkout c = new Checkout();
        c.checkoutPayment(new CreditCardPayment());
        c.checkoutPayment(new UPIPayments());
        c.checkoutPayment(new PayPalPayment());

    }
}
