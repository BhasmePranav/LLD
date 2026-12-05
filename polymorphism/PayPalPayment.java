public class PayPalPayment implements PaymentProcessor{

    @Override
    public void pay() {
        System.out.println("Paid Via PayPal Payments");
    }
}
