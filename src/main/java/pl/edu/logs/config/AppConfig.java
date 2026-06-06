package pl.edu.logs.config;

import java.nio.file.Path;

public final class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private final Path defaultLogPath;
    private final String dateTimePattern;

    private AppConfig() {
        this.defaultLogPath = Path.of("data", "sample.log");
        this.dateTimePattern = "yyyy-MM-dd HH:mm:ss";
    }

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public Path getDefaultLogPath() {
        return defaultLogPath;
    }

    public String getDateTimePattern() {
        return dateTimePattern;
    }
}
