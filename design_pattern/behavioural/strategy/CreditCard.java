package behavioural.strategy;

public class CreditCard implements PaymentStrategy{

    @Override
    public void pay(double amount) {
        System.out.println("Payment Done by Credit Card : "+amount);
    }
}
