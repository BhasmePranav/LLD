package structural.adapter;

public class PayPalAdapter implements Payment {

    private final PayPalPayment pp;

    public PayPalAdapter(PayPalPayment pp)
    {
        this.pp = pp;
    }


    @Override
    public void pay() {
        pp.payViaPaypal();

    }
}
