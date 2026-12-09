package appender;

import formatter.LogFormatter;
import lombok.AllArgsConstructor;
import model.LogMessage;

@AllArgsConstructor
public class ConsoleAppender implements LogAppender {
    private final LogFormatter formatter;

    @Override
    public void append(LogMessage message) {
        System.out.println(formatter.format(message));
    }
}
