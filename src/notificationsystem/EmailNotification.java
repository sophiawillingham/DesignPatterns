package notificationsystem;

public class EmailNotification extends NotificationDecorator {

    public EmailNotification(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {

        // send the original notification
        super.send(message);

        // send an email notification
        System.out.println("email: " + message);
    }
}