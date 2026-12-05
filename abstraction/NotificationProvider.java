public class NotificationProvider {

    public static void main(String[] args) {

        Notifications sms = new SMSNotification();
        Notifications email = new EmailNotification();
        Notifications push = new PushNotification();

        sms.nootifyUser();
        email.nootifyUser();
        push.nootifyUser();
    }
}
