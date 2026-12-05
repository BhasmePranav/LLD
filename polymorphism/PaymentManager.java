public class PaymentManager {

    public static void main(String[] args) {

        PaymentProcessor cc = new CreditCardPayments();
        PaymentProcessor upi = new UPIPayment();
        PaymentProcessor paypal = new PayPalPayment();

        cc.pay();
        upi.pay();
        paypal.pay();
    }
}
