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

    private Logger() {
    }

    public static Logger getInstance() {
        return instance;
    }

    // enable file logging safely
    public synchronized void enableFileLogging(String fileName) {
        output = new FileOutput(fileName);
    }

    // allow only one thread to log at a time
    public synchronized void log(LogLevel level, String message) {
        String entry = "[" + level + "] " + message;

        history.add(entry);
        output.write(entry);
    }

    // safely return a copy of the log history
    public synchronized List<String> getHistory() {
        return new ArrayList<>(history);
    }
}