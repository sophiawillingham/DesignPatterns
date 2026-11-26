package eventlogger;

import java.util.ArrayList;
import java.util.List;

public class MemoryOutput implements LogOutput {

    private final List<String> messages = new ArrayList<>();

    // store messages in memory
    @Override
    public synchronized void write(String message) {
        messages.add(message);
    }

    // return a copy of the stored messages
    public synchronized List<String> getMessages() {
        return new ArrayList<>(messages);
    }
}