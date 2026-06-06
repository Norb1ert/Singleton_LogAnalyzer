package pl.edu.logs.analysis;

import pl.edu.logs.model.LogEntry;
import pl.edu.logs.model.LogLevel;

import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class LogAnalyzer {
    private static volatile LogAnalyzer instance;

    private LogAnalyzer() {
    }

    public static LogAnalyzer getInstance() {
        if (instance == null) {
            synchronized (LogAnalyzer.class) {
                if (instance == null) {
                    instance = new LogAnalyzer();
                }
            }
        }

        return instance;
    }

    public LogReport analyze(List<LogEntry> entries) {
        Map<LogLevel, Long> countsByLevel = new EnumMap<>(LogLevel.class);
        for (LogLevel level : LogLevel.values()) {
            countsByLevel.put(level, 0L);
        }

        for (LogEntry entry : entries) {
            countsByLevel.merge(entry.level(), 1L, Long::sum);
        }

        Optional<LogEntry> firstError = entries.stream()
                .filter(entry -> entry.level() == LogLevel.ERROR)
                .min(Comparator.comparing(LogEntry::timestamp));

        Optional<LogEntry> lastEntry = entries.stream()
                .max(Comparator.comparing(LogEntry::timestamp));

        List<String> warningMessages = entries.stream()
                .filter(entry -> entry.level() == LogLevel.WARN)
                .map(LogEntry::message)
                .toList();

        return new LogReport(entries.size(), countsByLevel, firstError, lastEntry, warningMessages);
    }
}
