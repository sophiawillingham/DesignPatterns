package eventlogger;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Logger logger = Logger.getInstance();

        // create a task that logs 100 messages
        Runnable task = () -> {
            for (int i = 0; i < 100; i++) {
                logger.log(LogLevel.INFO,
                        Thread.currentThread().getName() + " message " + i);
            }
        };

        // create three threads
        Thread thread1 = new Thread(task, "thread 1");
        Thread thread2 = new Thread(task, "thread 2");
        Thread thread3 = new Thread(task, "thread 3");

        // start all three threads
        thread1.start();
        thread2.start();
        thread3.start();

        // wait for all threads to finish
        thread1.join();
        thread2.join();
        thread3.join();

        // check that no messages were lost
        System.out.println("\ntotal messages: " + logger.getHistory().size());
        System.out.println("test passed: " + (logger.getHistory().size() == 300));
    }
}