package notificationsystem;

public class SMSNotification extends NotificationDecorator {

    public SMSNotification(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {

        // send the original notification
        super.send(message);

        // send an sms notification
        System.out.println("sms: " + message);
    }
}