package notificationsystem;

public class SlackNotification extends NotificationDecorator {

    public SlackNotification(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {

        // send the original notification
        super.send(message);

        // send a slack notification
        System.out.println("slack: " + message);
    }
}