package eventlogger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogFormatter {

    // define the timestamp format
    private static final DateTimeFormatter dateFormat =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // format each log entry consistently
    public static String format(LogLevel level, String message) {

        String timestamp = LocalDateTime.now().format(dateFormat);

        return "[" + level + "] [" + timestamp + "] " + message;
    }
}