package notificationsystem;

public class SlackNotification extends NotificationDecorator {

    public SlackNotification(Notification notification) {
        super(notification);
    }

    @Override
    protected String getChannelName() {
        return "slack";
    }
}