package notificationsystem;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

public class NotificationPreferences {

    // store available notification channels
    private final Map<String, Function<Notification, Notification>>
            channels = new LinkedHashMap<>();

    // store disabled notification channels
    private final Set<String> disabledChannels = new HashSet<>();

    // store the user's notification history
    private final NotificationHistory history = new NotificationHistory();

    public NotificationPreferences(boolean sms, boolean email, boolean slack) {

        addChannel("sms", SMSNotification::new);
        addChannel("email", EmailNotification::new);
        addChannel("slack", SlackNotification::new);

        if (!sms) {
            disableChannel("sms");
        }

        if (!email) {
            disableChannel("email");
        }

        if (!slack) {
            disableChannel("slack");
        }
    }

    // add a notification channel
    public void addChannel(String name,
                           Function<Notification, Notification> channel) {
        channels.put(name, channel);
    }

    // enable a notification channel
    public void enableChannel(String name) {
        disabledChannels.remove(name);
    }

    // disable a notification channel
    public void disableChannel(String name) {
        disabledChannels.add(name);
    }

    // check if a notification channel is enabled
    public boolean isChannelEnabled(String name) {
        return channels.containsKey(name) &&
                !disabledChannels.contains(name);
    }

    // build a notification using the enabled channels
    public Notification createNotification() {

        Notification notification = new BasicNotification();

        List<String> selectedChannels = new ArrayList<>();
        selectedChannels.add("basic");

        for (String name : channels.keySet()) {
            if (isChannelEnabled(name)) {
                notification = channels.get(name).apply(notification);
                selectedChannels.add(name);
            }
        }

        Notification selectedNotification = notification;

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