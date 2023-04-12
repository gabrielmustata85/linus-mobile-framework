package org.example.config.ui;

import lombok.Data;
import org.example.enums.LogLevel;

import java.util.List;

import static org.example.enums.LogLevel.DEBUG;

@Data
public class LogSetting {
    private boolean enable = true;
    private List<String> excludeLogs;
    private LogLevel level = DEBUG;
    private String path = "./logs";
}
