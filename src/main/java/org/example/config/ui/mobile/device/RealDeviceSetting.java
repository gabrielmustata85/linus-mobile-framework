package org.example.config.ui.mobile.device;

import lombok.Data;

/**
 * Real device specific settings
 */
@Data
public class RealDeviceSetting {
    private boolean headless        = false;
    private int     launchTimeout   = 120;
    private String  name;
    private int     readyTimeout    = 60;
}
