package notificationsystem;

public class Main {

    public static void main(String[] args) {

        // create a basic notification
        Notification notification = new BasicNotification();

        // add email functionality
        notification = new EmailNotification(notification);

        // send the notification
        notification.send("system update available");
    }
}