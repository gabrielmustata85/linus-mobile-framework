package org.example.config.ui;

import lombok.Data;

/**
 * Playback setting.
 */
@Data
public class TimeoutSetting {
    private int explicitWait = 10;
    private long highlightDelay = 100;
    private int implicitWait = 1;
    private int pageLoadTimeout = 30;
    private int scriptTimeout = 10;
}
