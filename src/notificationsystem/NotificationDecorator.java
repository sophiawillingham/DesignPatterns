package notificationsystem;

public abstract class NotificationDecorator implements Notification {

    protected final Notification notification;

    public NotificationDecorator(Notification notification) {
        this.notification = notification;
    }

    // define the notification channel
    protected abstract String getChannelName();

    // send the original notification and the additional notification
    @Override
    public void send(String message) {
        notification.send(message);
        System.out.println(getChannelName() + ": " + message);
    }
}