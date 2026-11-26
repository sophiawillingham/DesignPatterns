package eventlogger;

import java.io.FileWriter;
import java.io.IOException;

public class FileOutput implements LogOutput {

    private final String fileName;

    public FileOutput(String fileName) {
        this.fileName = fileName;
    }

    // write the message to a file
    @Override
    public void write(String message) {
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(message + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("unable to write to log file");
        }
    }
}