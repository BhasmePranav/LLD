package behavioural.observer;

public class SMSNotification implements Observer{

    @Override
    public void notifiy(double amount) {
        System.out.println("Notifying Via SMS : "+amount);
    }
}
