package org.example.manager;

import org.apache.logging.log4j.Logger;
import org.example.config.ui.TimeoutSetting;
import org.example.config.ui.mobile.server.ServerSetting;
import org.example.enums.PlatformType;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.WebDriverWait;

import static java.time.Duration.ofSeconds;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.enums.Message.APP_TYPE_NOT_SUPPORTED;
import static org.example.enums.Message.ERROR_QUITTING_DRIVER;
import static org.example.enums.OS.ANDROID;
import static org.example.enums.OS.IOS;
import static org.example.enums.PlatformType.API;
import static org.example.enums.PlatformType.WEB;
import static org.example.sessions.ParallelSession.clearSession;
import static org.example.sessions.ParallelSession.getSession;
import static org.example.util.ErrorHandler.handleAndThrow;
import static org.example.util.ErrorHandler.throwError;

public final class DriverManager {
    private static final Logger LOGGER = getLogger ();

    /**
     * Closes the driver instance and clears driver session.
     */
    public static void closeDriver () {
        LOGGER.traceEntry ();
        LOGGER.info ("Closing driver instance");
        try {
            getSession ().getDriver ()
                .quit ();
            if (getSession ().getPlatformType () != WEB) {
                getSession ().getServiceManager ()
                    .stopServer ();
            }
        } catch (final WebDriverException e) {
            handleAndThrow (ERROR_QUITTING_DRIVER, e);
        } finally {
            clearSession ();
        }
        LOGGER.traceExit ();
    }

    /**
     * Creates driver instance.
     *
     * @param platformType the application type
     * @param driverKey the driver config key
     *
     * @return the driver instance
     */
    public static DriverManager createDriver (final PlatformType platformType, final String driverKey) {
        LOGGER.traceEntry ();
        LOGGER.info ("Creating Driver Instance for {} and driver key: {}", platformType, driverKey);
        getSession ().setPlatformType (platformType);
        getSession ().setConfigKey (driverKey);
        final var instance = new DriverManager (driverKey);
        instance.setupDriver ();
        return LOGGER.traceExit (instance);
    }

    private final PlatformType platformType;

    private DriverManager (final String driverKey) {
        LOGGER.traceEntry ();
        this.platformType = getSession ().getPlatformType ();
        getSession ().setConfigKey (driverKey);
        LOGGER.traceExit ();
    }

    private void setDriverWaits (final TimeoutSetting timeoutSetting) {
        LOGGER.traceEntry ();
        final var driver = getSession ().getDriver ();
        final var timeouts = driver.manage ()
            .timeouts ();
        timeouts.implicitlyWait (ofSeconds (timeoutSetting.getImplicitWait ()));
        if (this.platformType == WEB) {
            timeouts.pageLoadTimeout (ofSeconds (timeoutSetting.getPageLoadTimeout ()));
            timeouts.scriptTimeout (ofSeconds (timeoutSetting.getScriptTimeout ()));
        }
        getSession ().setWait (new WebDriverWait(driver, ofSeconds (timeoutSetting.getExplicitWait ())));
        LOGGER.traceExit ();
    }

    private void setupAppiumServer (final ServerSetting serverSetting) {
        getSession ().setServiceManager (new ServiceManager (serverSetting));
        getSession ().getServiceManager ()
            .startServer ();
    }

    private void setupDriver () {
        LOGGER.traceEntry ();
        if (this.platformType == API) {
            throwError (APP_TYPE_NOT_SUPPORTED, this.platformType);
        }
        final var settings = getSession ().getSetting ()
            .getUi ();
        if (this.platformType != WEB) {
            final var mobileSetting = getSession ().getMobileSetting ();
            setupAppiumServer (mobileSetting.getServer ());
        }
        final IDriverManager driverManager;
        switch (this.platformType) {
            case ANDROID:
                driverManager = new AndroidManager ();
                break;
            case IOS:
            default:
                driverManager = new IOSManager ();
                break;
        }
        driverManager.setupDriver ();
        setDriverWaits (settings.getTimeout ());
        LOGGER.traceExit ();
    }

}
