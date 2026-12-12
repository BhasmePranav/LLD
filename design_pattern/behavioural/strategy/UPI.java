package behavioural.strategy;

public class UPI implements PaymentStrategy{

    @Override
    public void pay(double amount) {
        System.out.println("Payment Done by UPI : "+amount);
    }
}
