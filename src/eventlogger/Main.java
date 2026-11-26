package eventlogger;

public class Main {

    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        // create a new output destination
        MemoryOutput memoryOutput = new MemoryOutput();

        // switch to the new output
        logger.setOutput(memoryOutput);

        logger.log(LogLevel.INFO, "application started");
        logger.log(LogLevel.DEBUG, "testing memory output");
        logger.log(LogLevel.ERROR, "example error");

        // display messages stored in memory
        System.out.println("messages stored in memory:");

        for (String message : memoryOutput.getMessages()) {
            System.out.println(message);
        }

        // switch back to console output
        logger.enableConsoleLogging();
        logger.log(LogLevel.INFO, "console output restored");
    }
}