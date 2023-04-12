package org.example.config.ui.mobile.device;

import lombok.Data;
import org.example.enums.ApplicationType;

import static org.example.enums.ApplicationType.NATIVE;

/**
 * Application specific settings.
 */
@Data
public class ApplicationSetting {
    private String          bundleId;
    private boolean         external;
    private int             installTimeout = 30;
    private String          path;
    private ApplicationType type           = NATIVE;
    private String          waitActivity;
    private int             waitTimeout    = 30;
}
