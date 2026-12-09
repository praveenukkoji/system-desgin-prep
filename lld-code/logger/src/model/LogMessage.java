package model;

import enums.LogLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LogMessage {
    private LogLevel level;
    private String message;
    private long timestamp;
}
