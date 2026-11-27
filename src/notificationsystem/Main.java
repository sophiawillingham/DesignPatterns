package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // create notification preferences
        NotificationPreferences preferences =
                new NotificationPreferences(true, true, false);

        // send the first notification
        preferences.createNotification().send("system update available");

        // add another notification channel
        preferences.addChannel("slack", SlackNotification::new);

        // send the second notification
        preferences.createNotification().send("maintenance scheduled");

        // display notification history
        System.out.println("\nnotification history:");

        for (String entry : preferences.getHistory()) {
            System.out.println(entry);
        }
    }
}