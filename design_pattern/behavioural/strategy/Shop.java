package behavioural.strategy;

public class Shop {

    public static void main(String[] args) {

        PaymentStrategy upi = new UPI();
        PaymentStrategy cc = new CreditCard();
        PaymentStrategy cash = new Cash();

        PaymentService ps = new PaymentService(upi);
        ps.makePayment(5000.0);

        ps.setPaymentStrategy(cc);
        ps.makePayment(4000.0);

        PaymentService payByCash = new PaymentService(cash);
        payByCash.makePayment(9000.0);



    }
}
