package behavioural.observer;

public class EmailNotification implements Observer{

    @Override
    public void notifiy(double amount) {
        System.out.println("Notifying Via EMail : "+amount);
    }
}
