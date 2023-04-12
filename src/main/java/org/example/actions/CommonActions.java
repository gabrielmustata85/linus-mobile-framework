package org.example.actions;

import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.Logger;
import org.example.builders.Locator;
import org.example.exception.FrameworkError;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Sequence;

import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

import static java.text.MessageFormat.format;
import static java.time.Duration.ofMillis;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.drivers.DriverActions.withDriver;
import static org.example.actions.elements.ElementFinder.find;
import static org.example.enums.Message.DRIVER_ERROR_OCCURRED;
import static org.example.enums.PlatformType.WEB;
import static org.example.enums.WaitStrategy.CLICKABLE;
import static org.example.enums.WaitStrategy.VISIBLE;
import static org.example.sessions.ParallelSession.getSession;
import static org.example.util.ErrorHandler.handleAndThrow;

/**
 * Common action methods to perform different actions on devices / browsers and on elements.
 */
@SuppressWarnings("unchecked")
public final class CommonActions {
    private static final String HIGHLIGHT_STYLE = "highlight.style";
    private static final Logger LOGGER = getLogger();

    /**
     * Gets driver specific attributes.
     *
     * @param action       action to get driver specific attributes
     * @param defaultValue default value if any error occurred
     * @param <D>          driver type
     * @param <E>          attribute type
     * @return driver specific attribute.
     */
    public static <D extends WebDriver, E> E getDriverAttribute(final Function<D, E> action, final E defaultValue) {
        LOGGER.traceEntry();
        try {
            return LOGGER.traceExit(action.apply((D) getSession().getDriver()));
        } catch (final FrameworkError e) {
            if (defaultValue != null) {
                return defaultValue;
            } else {
                throw e;
            }
        }
    }

    /**
     * Gets element specific attributes.
     *
     * @param action       action to get element specific attributes
     * @param locator      locator to find element
     * @param defaultValue default value if any error occurred
     * @param <E>          attribute type
     * @return element specific attribute.
     */
    public static <E> E getElementAttribute(final Function<WebElement, E> action, final Locator locator,
                                            final E defaultValue) {
        LOGGER.traceEntry();
        try {
//            prepareElementAction(find(locator, VISIBLE), "green");
            return LOGGER.traceExit(action.apply(find(locator, VISIBLE)));
        } catch (final FrameworkError e) {
            return defaultValue;
        }
    }

    /**
     * Perform driver specific action.
     *
     * @param action action to perform
     * @param <D>    driver type
     */
    public static <D extends WebDriver> void performDriverAction(final Consumer<D> action) {
        LOGGER.traceEntry();
        try {
            action.accept((D) getSession().getDriver());
        } catch (final WebDriverException e) {
            handleAndThrow(DRIVER_ERROR_OCCURRED, e, e.getMessage());
        }
        LOGGER.traceExit();
    }

    /**
     * Perform element specific action.
     *
     * @param action  action to perform
     * @param locator locator to find element
     */
    public static void performElementAction(final Consumer<WebElement> action, final Locator locator) {
        LOGGER.traceEntry();
        try {
//            prepareElementAction(find(locator, CLICKABLE), "red");
            action.accept(find(locator, CLICKABLE));
        } catch (final WebDriverException e) {
            handleAndThrow(DRIVER_ERROR_OCCURRED, e, e.getMessage());
        }
        LOGGER.traceExit();
    }

    /**
     * Perform element specific action with Driver.
     *
     * @param action  action to perform
     * @param locator locator to find element
     * @param <D>     Type of Driver
     */
    public static <D extends WebDriver> void performElementAction(final BiConsumer<D, WebElement> action,
                                                                  final Locator locator) {
        LOGGER.traceEntry();
        try {
//            prepareElementAction(find(locator, CLICKABLE), "red");
            action.accept((D) getSession().getDriver(), find(locator, CLICKABLE));
        } catch (final WebDriverException e) {
            handleAndThrow(DRIVER_ERROR_OCCURRED, e, e.getMessage());
        }
        LOGGER.traceExit();
    }

    /**
     * Perform Gestures on Mobile.
     *
     * @param sequences Collection of Sequences of gestures.
     */
    public static void performMobileGestures(final Collection<Sequence> sequences) {
        LOGGER.traceEntry();
        try {
            performDriverAction(driver -> ((AppiumDriver) driver).perform(sequences));
        } catch (final WebDriverException e) {
            handleAndThrow(DRIVER_ERROR_OCCURRED, e, e.getMessage());
        }
        LOGGER.traceExit();
    }

//    private static void highlight(final String color, final WebElement element) {
//        if (getSession().getWebSetting()
//                .isHighlight()) {
//            final var style = element.getAttribute("style");
//            getSession().setSharedData(HIGHLIGHT_STYLE, style);
//            withDriver().executeScript("arguments[0].setAttribute('style', arguments[1] + arguments[2]);", element,
//                    style, format("color: {0}; border: 3px solid {0};", color));
//            withDriver().pause(ofMillis(getSession().getSetting()
//                    .getUi()
//                    .getTimeout()
//                    .getHighlightDelay()));
//        }
//    }
//
//    private static void prepareElementAction(final WebElement element, final String color) {
//        if (getSession().getPlatformType() == WEB) {
//            highlight(color, element);
//            unhighlight(element);
//        }
//    }
//
//    private static void unhighlight(final WebElement element) {
//        if (getSession().getWebSetting()
//                .isHighlight()) {
//            final var style = getSession().getSharedData(HIGHLIGHT_STYLE);
//            withDriver().executeScript("arguments[0].setAttribute('style', arguments[1]);", element, style);
//            getSession().removeSharedData(HIGHLIGHT_STYLE);
//        }
//    }

    private CommonActions() {
        // Utility class
    }
}

