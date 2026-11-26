package eventlogger;

import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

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

    // change the output destination
    public synchronized void setOutput(LogOutput output) {
        this.output = output;
    }

    // enable console logging
    public synchronized void enableConsoleLogging() {
        setOutput(new ConsoleOutput());
    }

    // enable file logging
    public synchronized void enableFileLogging(String fileName) {
        setOutput(new FileOutput(fileName));
    }

    // format and store each log message
    public synchronized void log(LogLevel level, String message) {

        String entry = LogFormatter.format(level, message);

        history.add(entry);
        output.write(entry);
    }

    // safely return a copy of the log history
    public synchronized List<String> getHistory() {
        return new ArrayList<>(history);
    }

    // retrieve messages with a specific severity level
    public synchronized List<String> getHistory(LogLevel level) {

        List<String> filteredHistory = new ArrayList<>();

        for (String entry : history) {
            if (entry.startsWith("[" + level + "] ")) {
                filteredHistory.add(entry);
            }
        }

        return filteredHistory;
    }

    // save the log history to an archive file
    public synchronized void archiveLogs(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {

            for (String entry : history) {
                writer.write(entry + System.lineSeparator());
            }

            writer.flush();
            System.out.println("logs archived successfully");

        } catch (IOException e) {
            System.err.println("unable to archive logs");
        }
    }
}