package eventlogger;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Logger logger = Logger.getInstance();

        // test timestamps on different messages
        logger.log(LogLevel.INFO, "application started");

        Thread.sleep(1000);

        logger.log(LogLevel.DEBUG, "checking settings");

        Thread.sleep(1000);

        logger.log(LogLevel.ERROR, "unable to load file");
    }
}