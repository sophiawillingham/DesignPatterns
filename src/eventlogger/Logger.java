package eventlogger;

import java.util.ArrayList;
import java.util.List;

public class Logger {

    // one instance
    private static final Logger instance = new Logger();

    // store previously logged messages
    private final List<String> history = new ArrayList<>();

    // use the console as the default output
    private LogOutput output = new ConsoleOutput();

    // prevent other classes from creating new instances
    private Logger() {
    }

    // return the same logger instance
    public static Logger getInstance() {
        return instance;
    }

    // log and store a message
    public void log(LogLevel level, String message) {
        String entry = "[" + level + "] " + message;

        history.add(entry);
        output.write(entry);
    }

    // return a copy of the log history
    public List<String> getHistory() {
        return new ArrayList<>(history);
    }
}