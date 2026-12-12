package behavioural.strategy;

public class Cash implements PaymentStrategy{

    @Override
    public void pay(double amount) {
        System.out.println("Payment Done by Cash : "+amount);
    }
}
