package org.example.config.ui.mobile;

import lombok.Data;
import org.example.config.ui.mobile.device.DeviceSetting;
import org.example.config.ui.mobile.server.ServerSetting;

/**
 * Mobile settings.
 */
@Data
public class MobileSetting {
    private DeviceSetting device = new DeviceSetting ();
    private ServerSetting server = new ServerSetting ();
}
