public class CreditCardPayments implements PaymentProcessor{

    @Override
    public void pay() {
        System.out.println("Paid Via Credit Card Payments");
    }
}
