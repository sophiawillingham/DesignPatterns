package eventlogger;

public class Main {

    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        // test console output
        logger.log(LogLevel.INFO, "console logging started");

        // switch to file output
        logger.enableFileLogging("dynamic_logs.txt");
        logger.log(LogLevel.DEBUG, "switched to file logging");
        logger.log(LogLevel.ERROR, "unable to load file");

        // switch back to console output
        logger.enableConsoleLogging();
        logger.log(LogLevel.INFO, "switched back to console logging");

        // verify all messages are stored
        System.out.println("total messages: " + logger.getHistory().size());
    }
}