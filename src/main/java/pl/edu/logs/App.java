package pl.edu.logs;

import pl.edu.logs.analysis.LogAnalyzer;
import pl.edu.logs.analysis.LogReport;
import pl.edu.logs.config.AppConfig;
import pl.edu.logs.model.LogEntry;
import pl.edu.logs.parser.LogParser;
import pl.edu.logs.service.LogFileReader;

import java.nio.file.Path;
import java.util.List;

public class App {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        Path logPath = args.length > 0 ? Path.of(args[0]) : config.getDefaultLogPath();

        LogFileReader reader = new LogFileReader();
        LogParser parser = new LogParser();
        LogAnalyzer analyzer = LogAnalyzer.getInstance();

        List<String> lines = reader.readLines(logPath);
        List<LogEntry> entries = parser.parse(lines);
        LogReport report = analyzer.analyze(entries);

        System.out.println("Analiza pliku: " + logPath);
        System.out.println(report.format());
    }
}
