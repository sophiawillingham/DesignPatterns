package eventlogger;

public interface LogOutput {

    // define how log messages are written
    void write(String message);
}