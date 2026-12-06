package dip;

public class SMSNotification implements NotificationService{

    @Override
    public void send() {
        System.out.println("Sending Notification through SMS");
    }
}
