package pl.edu.logs.parser;

import pl.edu.logs.config.AppConfig;
import pl.edu.logs.model.LogEntry;
import pl.edu.logs.model.LogLevel;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {
    private static final Pattern LOG_PATTERN = Pattern.compile(
            "^(?<date>\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}) \\[(?<level>INFO|WARN|ERROR|DEBUG)] (?<message>.+)$"
    );

    private final DateTimeFormatter formatter;

    public LogParser() {
        this.formatter = DateTimeFormatter.ofPattern(AppConfig.getInstance().getDateTimePattern());
    }

    public List<LogEntry> parse(List<String> lines) {
        List<LogEntry> entries = new ArrayList<>();

        for (String line : lines) {
            parseLine(line).ifPresent(entries::add);
        }

        return entries;
    }

    private Optional<LogEntry> parseLine(String line) {
        Matcher matcher = LOG_PATTERN.matcher(line);
        if (!matcher.matches()) {
            return Optional.empty();
        }

        try {
            LocalDateTime timestamp = LocalDateTime.parse(matcher.group("date"), formatter);
            LogLevel level = LogLevel.valueOf(matcher.group("level"));
            String message = matcher.group("message");
            return Optional.of(new LogEntry(timestamp, level, message));
        } catch (DateTimeParseException exception) {
            return Optional.empty();
        }
    }
}
