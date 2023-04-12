package org.example.config.ui;

import lombok.Data;
import org.example.config.ui.mobile.MobileSetting;

import java.util.Map;

import static org.example.util.SettingUtils.getSetting;

/**
 */
@Data
public class UISetting {
    private LogSetting                 logging    = new LogSetting ();
    private Map<String, MobileSetting> mobile;
    private ScreenshotSetting          screenshot = new ScreenshotSetting ();
    private TimeoutSetting             timeout    = new TimeoutSetting ();

    /**
     * Get Mobile settings.
     *
     * @param key config key for mobile
     *
     * @return the {@link MobileSetting}
     */
    public MobileSetting getMobileSetting (final String key) {
        return getSetting (this.mobile, key);
    }

}
