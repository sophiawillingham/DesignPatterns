package notificationsystem;

public class BasicNotification implements Notification {

    // send a basic notification
    @Override
    public void send(String message) {
        System.out.println("notification: " + message);
    }
}