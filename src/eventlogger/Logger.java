package eventlogger;

import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    // one instance
    private static final Logger instance = new Logger();

    // store previously logged messages
    private final List<String> history = new ArrayList<>();

    // use the console as the default output
    private LogOutput output = new ConsoleOutput();

    // define the timestamp format
    private final DateTimeFormatter dateFormat =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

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

    // log a message with its timestamp
    public synchronized void log(LogLevel level, String message) {

        String timestamp = LocalDateTime.now().format(dateFormat);

        String entry = "[" + level + "] " + timestamp + " " + message;

        history.add(entry);
        output.write(entry);
    }

    // safely return a copy of the log history
    public synchronized List<String> getHistory() {
        return new ArrayList<>(history);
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