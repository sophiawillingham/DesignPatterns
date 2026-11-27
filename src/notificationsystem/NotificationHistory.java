package notificationsystem;

import java.util.ArrayList;
import java.util.List;

public class NotificationHistory {

    private final List<String> history = new ArrayList<>();

    // store a sent notification
    public void add(String message, List<String> channels) {
        history.add("message: " + message +
                " | channels: " + String.join(", ", channels));
    }

    // return a copy of the notification history
    public List<String> getHistory() {
        return new ArrayList<>(history);
    }
}