package org.example.config;

import lombok.Data;
import org.apache.logging.log4j.Logger;
import org.example.config.ui.UISetting;

import static org.apache.logging.log4j.LogManager.getLogger;

/**
 * Framework setting.
 */
@Data
public class FrameworkSetting {

    private static final Logger LOGGER = getLogger ();

    private UISetting ui;
}
