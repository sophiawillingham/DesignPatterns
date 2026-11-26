package eventlogger;

public class Main {

    public static void main(String[] args) {

        // request the logger twice
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // check that both variables reference the same instance
        System.out.println(logger1 == logger2);
    }
}