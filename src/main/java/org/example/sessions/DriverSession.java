package org.example.sessions;


import lombok.Data;
import org.apache.logging.log4j.Logger;
import org.example.config.FrameworkSetting;
import org.example.config.ui.mobile.MobileSetting;
import org.example.enums.PlatformType;
import org.example.manager.ServiceManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.HashMap;
import java.util.Map;

import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.util.SettingUtils.loadSetting;

/**
 * Driver session class containing everything needed to handle current session.
 *
 * @param <D> {@link WebDriver}
 */
@SuppressWarnings("unchecked")
@Data
public class DriverSession<D extends WebDriver> {
    private static final Logger LOGGER = getLogger();

    private String configKey;
    private D driver;
    private PlatformType platformType;
    private ServiceManager serviceManager;
    private final FrameworkSetting setting;
    private Map<String, Object> sharedData;
    private WebDriverWait wait;

    /**
     * Driver session constructor.
     */
    DriverSession() {
        this.setting = loadSetting();
        this.sharedData = new HashMap<>();
        LOGGER.traceExit();
    }

    /**
     * Clears all the shared data for the session
     */
    public void clearSharedData() {
        this.sharedData.clear();
    }

    /**
     * Gets Current Mobile settings
     *
     * @return Mobile setting
     */
    public MobileSetting getMobileSetting() {
        return this.setting.getUi()
                .getMobileSetting(this.configKey);
    }

    /**
     * Gets the shared data.
     *
     * @param key Key of data to be retrieved
     * @param <T> Type of data
     * @return Saved data
     */
    public <T> T getSharedData(final String key) {
        return (T) this.sharedData.get(key);
    }


    /**
     * Removes the shared data.
     *
     * @param key Key to shared data
     * @param <T> Type of shared data
     * @return Data which is now removed
     */
    public <T> T removeSharedData(final String key) {
        return (T) this.sharedData.remove(key);
    }

    /**
     * Save shared data.
     *
     * @param key  Key of data
     * @param data Data to be saved
     * @param <T>  Type of data
     */
    public <T> void setSharedData(final String key, final T data) {
        this.sharedData.put(key, data);
    }
}
