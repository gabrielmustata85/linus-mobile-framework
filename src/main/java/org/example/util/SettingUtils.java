package org.example.util;

import org.apache.logging.log4j.Logger;
import org.example.config.FrameworkSetting;

import java.util.Map;

import static java.lang.String.join;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.enums.Message.CONFIG_KEY_NOT_FOUND;
import static org.example.util.ErrorHandler.throwError;
import static org.example.util.JsonUtil.fromFile;

/**
 * Utility class to ready config JSON file.
 */
public final class SettingUtils {
    private static final Logger LOGGER = getLogger ();

    private static FrameworkSetting frameworkSetting;

    /**
     * Gets the settings object from Map.
     *
     * @param settings Settings Map
     * @param key Setting key
     * @param <T> Setting object type
     *
     * @return Setting object
     */
    public static <T> T getSetting (final Map<String, T> settings, final String key) {
        LOGGER.traceEntry ("Key: {}", key);
        if (!settings.containsKey (key)) {
            final var keys = join (", ", settings.keySet ());
            throwError (CONFIG_KEY_NOT_FOUND, key, keys);
        }
        return LOGGER.traceExit (settings.get (key));
    }

    /**
     * Loads the config JSON file only once.
     *
     * @return {@link FrameworkSetting}
     */
    public static FrameworkSetting loadSetting () {
        LOGGER.traceEntry ();
        if (frameworkSetting == null) {
            frameworkSetting = fromFile ("config.json", FrameworkSetting.class);
        }
        return LOGGER.traceExit (frameworkSetting);
    }

    private SettingUtils() {
        // Util class
    }
}
