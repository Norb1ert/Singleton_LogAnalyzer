package pl.edu.logs.model;

import java.time.LocalDateTime;

public record LogEntry(LocalDateTime timestamp, LogLevel level, String message) {
    public String toDisplayString() {
        return timestamp + " [" + level + "] " + message;
    }
}
