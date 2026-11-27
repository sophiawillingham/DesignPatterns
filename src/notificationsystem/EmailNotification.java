package notificationsystem;

public class EmailNotification extends NotificationDecorator {

    public EmailNotification(Notification notification) {
        super(notification);
    }

    @Override
    protected String getChannelName() {
        return "email";
    }
}