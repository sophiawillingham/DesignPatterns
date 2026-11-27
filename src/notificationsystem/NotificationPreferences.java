package notificationsystem;

public class NotificationPreferences {

    private boolean sms;
    private boolean email;
    private boolean slack;

    // set the user's notification preferences
    public NotificationPreferences(boolean sms, boolean email, boolean slack) {
        this.sms = sms;
        this.email = email;
        this.slack = slack;
    }

    // build a notification based on user preferences
    public Notification createNotification() {

        Notification notification = new BasicNotification();

        if (sms) {
            notification = new SMSNotification(notification);
        }

        if (email) {
            notification = new EmailNotification(notification);
        }

        if (slack) {
            notification = new SlackNotification(notification);
        }

        return notification;
    }
}