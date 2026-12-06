package ocp;

public class PayPalPayment implements PaymentMode{

    @Override
    public void pay()
    {
        System.out.println("Paid Via PayPal Mode");
    }
}
