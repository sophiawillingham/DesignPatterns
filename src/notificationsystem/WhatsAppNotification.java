package notificationsystem;

public class WhatsAppNotification extends NotificationDecorator {

    public WhatsAppNotification(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {

        // send the original notification
        super.send(message);

        // send a whatsapp notification
        System.out.println("whatsapp: " + message);
    }
}