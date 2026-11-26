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
}