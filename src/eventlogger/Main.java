package eventlogger;

public class Main {

    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        // test console logging
        logger.log(LogLevel.INFO, "application started");

        // test file logging
        logger.enableFileLogging("logs.txt");

        logger.log(LogLevel.INFO, "file logging started");
        logger.log(LogLevel.DEBUG, "checking settings");
        logger.log(LogLevel.ERROR, "unable to load file");

        System.out.println("logs saved to file");
    }
}