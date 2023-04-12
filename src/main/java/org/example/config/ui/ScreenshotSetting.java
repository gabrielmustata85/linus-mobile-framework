package org.example.config.ui;

import lombok.Data;

/**
 * Screenshot setting.
 */
@Data
public class ScreenshotSetting {
    private boolean enabled   = false;
    private String  extension = "png";
    private String  path      = "./screenshots";
    private String  prefix    = "SCR";
}
