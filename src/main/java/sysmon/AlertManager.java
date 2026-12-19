package sysmon;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;

public class AlertManager {

    public void check(String name, double value, double limit) {
        if (value > limit) {
            String msg = String.format("[WARNING] %s at %.1f%% (limit %.0f%%)",
                    name, value, limit);
            System.out.println("  " + msg);
            writeToLog(msg);
        }
    }

    private void writeToLog(String msg) {
        String line = LocalDateTime.now() + " " + msg + System.lineSeparator();
        try {
            Files.writeString(Path.of("alerts.log"), line,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Could not write log: " + e.getMessage());
        }
    }
}