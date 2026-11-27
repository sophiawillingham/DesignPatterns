package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // create notification preferences
        NotificationPreferences preferences =
                new NotificationPreferences(true, true, false);

        // add a new notification channel
        preferences.addChannel("whatsapp", WhatsAppNotification::new);

        // send notifications through the selected channels
        preferences.createNotification().send("system update available");
    }
}