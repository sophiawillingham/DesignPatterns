package notificationsystem;

public class WhatsAppNotification extends NotificationDecorator {

    public WhatsAppNotification(Notification notification) {
        super(notification);
    }

    @Override
    protected String getChannelName() {
        return "whatsapp";
    }
}