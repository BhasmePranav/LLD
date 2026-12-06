package ocp;

public class CreditCardPayment implements PaymentMode {

    @Override
    public void pay()
    {
        System.out.println("Paid Via Credit card");
    }

}

