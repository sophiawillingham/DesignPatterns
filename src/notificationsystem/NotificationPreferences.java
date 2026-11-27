package notificationsystem;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public class NotificationPreferences {

    // store the user's selected notification channels
    private final Map<String, Function<Notification, Notification>>
            channels = new LinkedHashMap<>();

    public NotificationPreferences(boolean sms, boolean email, boolean slack) {

        if (sms) {
            addChannel("sms", SMSNotification::new);
        }

        if (email) {
            addChannel("email", EmailNotification::new);
        }

        if (slack) {
            addChannel("slack", SlackNotification::new);
        }
    }

    // add a notification channel
    public void addChannel(String name,
                           Function<Notification, Notification> channel) {
        channels.put(name, channel);
    }

    // build a notification using the selected channels
    public Notification createNotification() {

        Notification notification = new BasicNotification();

        for (Function<Notification, Notification> channel : channels.values()) {
            notification = channel.apply(notification);
        }

        return notification;
    }
}