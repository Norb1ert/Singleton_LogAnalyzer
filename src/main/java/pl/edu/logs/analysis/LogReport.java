package pl.edu.logs.analysis;

import pl.edu.logs.model.LogEntry;
import pl.edu.logs.model.LogLevel;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public record LogReport(
        int totalEntries,
        Map<LogLevel, Long> countsByLevel,
        Optional<LogEntry> firstError,
        Optional<LogEntry> lastEntry,
        List<String> warningMessages
) {
    public String format() {
        StringBuilder builder = new StringBuilder();
        builder.append("Liczba wpisow: ").append(totalEntries).append(System.lineSeparator());
        builder.append("INFO: ").append(countsByLevel.get(LogLevel.INFO)).append(System.lineSeparator());
        builder.append("WARN: ").append(countsByLevel.get(LogLevel.WARN)).append(System.lineSeparator());
        builder.append("ERROR: ").append(countsByLevel.get(LogLevel.ERROR)).append(System.lineSeparator());
        builder.append("DEBUG: ").append(countsByLevel.get(LogLevel.DEBUG)).append(System.lineSeparator());

        builder.append("Pierwszy blad: ")
                .append(firstError.map(LogEntry::toDisplayString).orElse("brak"))
                .append(System.lineSeparator());

        builder.append("Ostatni wpis: ")
                .append(lastEntry.map(LogEntry::toDisplayString).orElse("brak"))
                .append(System.lineSeparator());

        builder.append("Ostrzezenia:").append(System.lineSeparator());
        if (warningMessages.isEmpty()) {
            builder.append("- brak").append(System.lineSeparator());
        } else {
            warningMessages.forEach(message -> builder.append("- ").append(message).append(System.lineSeparator()));
        }

        return builder.toString();
    }
}
