package eventlogger;

public class Logger {

    // one instance
    private static final Logger instance = new Logger();

    private Logger() {
    }

    // return the same instance every time
    public static Logger getInstance() {
        return instance;
    }

    // log a message with its severity level
    public void log(LogLevel level, String message) {
        System.out.println("[" + level + "] " + message);
    }
}