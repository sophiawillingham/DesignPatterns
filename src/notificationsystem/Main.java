package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // create preferences with multiple channels
        NotificationPreferences preferences =
                new NotificationPreferences(true, true, true);

        preferences.addChannel("whatsapp", WhatsAppNotification::new);

        Notification notification = preferences.createNotification();

        // reuse the same notification object
        notification.send("system update available");
        notification.send("maintenance scheduled");
    }
}