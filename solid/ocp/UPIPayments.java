package ocp;

public class UPIPayments implements PaymentMode{

    @Override
    public void pay()
    {
        System.out.println("Paid Via UPI mode");
    }
}
