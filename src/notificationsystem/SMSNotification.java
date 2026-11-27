package notificationsystem;

public class SMSNotification extends NotificationDecorator {

    public SMSNotification(Notification notification) {
        super(notification);
    }

    @Override
    protected String getChannelName() {
        return "sms";
    }
}