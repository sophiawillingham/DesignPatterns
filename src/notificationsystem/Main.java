package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // enable all three notification channels
        NotificationPreferences preferences =
                new NotificationPreferences(true, true, true);

        // send the first notification
        preferences.createNotification().send("system update available");

        // disable sms and slack
        preferences.disableChannel("sms");
        preferences.disableChannel("slack");

        System.out.println("\nafter disabling sms and slack:");
        preferences.createNotification().send("maintenance scheduled");

        // enable sms again
        preferences.enableChannel("sms");

        System.out.println("\nafter enabling sms:");
        preferences.createNotification().send("maintenance completed");

        // display notification history
        System.out.println("\nnotification history:");

        for (String entry : preferences.getHistory()) {
            System.out.println(entry);
        }
    }
}