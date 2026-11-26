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

    // enable file logging
    public void enableFileLogging(String fileName) {
        output = new FileOutput(fileName);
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