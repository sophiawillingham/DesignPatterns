package notificationsystem;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class NotificationPreferences {

    // store the user's selected notification channels
    private final Map<String, Function<Notification, Notification>>
            channels = new LinkedHashMap<>();

    // store the user's notification history
    private final NotificationHistory history = new NotificationHistory();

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

        Notification selectedNotification = notification;

        List<String> selectedChannels = new ArrayList<>();
        selectedChannels.add("basic");
        selectedChannels.addAll(channels.keySet());

        // send the notification and record its history
        return message -> {
            selectedNotification.send(message);
            history.add(message, selectedChannels);
        };
    }

    // retrieve the user's notification history
    public List<String> getHistory() {
        return history.getHistory();
    }
}