package eventlogger;

public class ConsoleOutput implements LogOutput {

    @Override
    public void write(String message) {

        // display the message in the console
        System.out.println(message);
    }
}