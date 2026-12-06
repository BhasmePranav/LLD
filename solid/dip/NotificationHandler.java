package dip;

public class NotificationHandler {

    public static void main(String[] args) {

        NotificationManager email = new NotificationManager(new EmailNotification());
        email.notifyUser();

        NotificationManager sms = new NotificationManager(new SMSNotification());
        sms.notifyUser();

    }
}
