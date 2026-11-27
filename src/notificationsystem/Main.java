package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // enable all three notification channels
        NotificationPreferences preferences =
                new NotificationPreferences(true, true, true);

        // create a notification with multiple channels
        Notification notification = preferences.createNotification();

        // send one message through all selected channels
        notification.send("important system update");
    }
}