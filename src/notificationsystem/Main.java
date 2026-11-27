package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // create preferences for the first user
        NotificationPreferences user1 =
                new NotificationPreferences(true, false, true);

        // create preferences for the second user
        NotificationPreferences user2 =
                new NotificationPreferences(false, true, false);

        // send notifications based on preferences
        System.out.println("user 1:");
        user1.createNotification().send("system update available");

        System.out.println("\nuser 2:");
        user2.createNotification().send("system update available");
    }
}