package eventlogger;

public class Main {

    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        // test each severity level
        logger.log(LogLevel.INFO, "application started");
        logger.log(LogLevel.DEBUG, "checking application settings");
        logger.log(LogLevel.ERROR, "unable to load file");
    }
}