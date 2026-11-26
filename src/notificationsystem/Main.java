package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // create a basic notification
        Notification notification = new BasicNotification();

        // send a notification
        notification.send("system update available");
    }
}