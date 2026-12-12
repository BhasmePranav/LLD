package structural.adapter;

public class PaymentHandler {

    public static void main(String[] args) {

        Payment ppa = new PayPalAdapter(new PayPalPayment());
        ppa.pay();

    }
}
