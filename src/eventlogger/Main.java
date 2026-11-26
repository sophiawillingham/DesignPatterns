package eventlogger;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Logger logger = Logger.getInstance();

        // test singleton
        System.out.println("singleton test: " +
                (logger == Logger.getInstance()));

        // test severity levels and console output
        logger.log(LogLevel.INFO, "application started");
        logger.log(LogLevel.DEBUG, "checking settings");
        logger.log(LogLevel.ERROR, "example error");

        // test severity filtering
        System.out.println("\nerror logs:");
        for (String entry : logger.getHistory(LogLevel.ERROR)) {
            System.out.println(entry);
        }

        // test file output
        logger.enableFileLogging("logs.txt");
        logger.log(LogLevel.INFO, "testing file output");

        // test extensibility
        MemoryOutput memoryOutput = new MemoryOutput();
        logger.setOutput(memoryOutput);
        logger.log(LogLevel.INFO, "testing memory output");

        System.out.println("memory output test: " +
                (memoryOutput.getMessages().size() == 1));

        // test thread safety
        int initialCount = logger.getHistory().size();

        Runnable task = () -> {
            for (int i = 0; i < 100; i++) {
                logger.log(LogLevel.DEBUG, "thread message " + i);
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        Thread thread3 = new Thread(task);

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        System.out.println("thread safety test: " +
                (logger.getHistory().size() == initialCount + 300));

        // test archiving
        logger.archiveLogs("archive.txt");

        // restore console output
        logger.enableConsoleLogging();
        logger.log(LogLevel.INFO, "all tests completed");
    }
}