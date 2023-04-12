package org.example.config.ui.mobile.device;

import lombok.Data;

/**
 * Virtual device specific settings
 */
@Data
public class VirtualDeviceSetting {
    private boolean connectKeyboard = true;
    private boolean headless        = false;
    private int     launchTimeout   = 120;
    private String  name;
    private int     readyTimeout    = 60;
}
