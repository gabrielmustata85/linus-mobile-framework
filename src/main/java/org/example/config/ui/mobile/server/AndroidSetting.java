package org.example.config.ui.mobile.server;

import lombok.Data;

/**
 * Android Appium server settings.
 */
@Data
public class AndroidSetting {
    private int     bootstrapPort;
    private boolean reboot          = false;
    private boolean suppressAdbKill = true;
}
