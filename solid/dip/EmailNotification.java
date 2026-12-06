package dip;

public class EmailNotification implements NotificationService{

    @Override
    public void send() {
        System.out.println("Sending Notification through EMAIL");
    }
}
