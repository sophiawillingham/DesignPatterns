package eventlogger;

public class Main {

    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        // create example logs
        logger.log(LogLevel.INFO, "application started");
        logger.log(LogLevel.DEBUG, "checking settings");
        logger.log(LogLevel.ERROR, "unable to load file");

        // archive all logged messages
        logger.archiveLogs("archive.txt");
    }
}