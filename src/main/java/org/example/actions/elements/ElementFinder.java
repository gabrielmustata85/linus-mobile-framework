package org.example.actions.elements;

import org.apache.logging.log4j.Logger;
import org.example.builders.Locator;
import org.example.enums.WaitStrategy;
import org.example.exception.FrameworkError;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static java.text.MessageFormat.format;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.enums.Message.ELEMENT_NOT_FOUND;
import static org.example.sessions.ParallelSession.getSession;
import static org.example.util.ErrorHandler.handleAndThrow;
import static org.example.util.ErrorHandler.throwError;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

/**
 * Finds element on UI.
 *
 */
public final class ElementFinder {
    private static final Logger LOGGER = getLogger ();

    /**
     * Find single element on UI.
     *
     * @param locator {@link Locator} to find element
     * @param waitStrategy {@link WaitStrategy} for finding the element
     *
     * @return {@link WebElement}
     */
    public static WebElement find (final Locator locator, final WaitStrategy waitStrategy) {
        LOGGER.traceEntry ();
        final var elements = finds (locator, waitStrategy);
        if (elements.isEmpty ()) {
            throwError (ELEMENT_NOT_FOUND, locator.getName (), getSession ().getPlatformType ());
        }
        if (locator.getFilter () != null) {
            return elements.stream ()
                .filter (locator.getFilter ())
                .findFirst ()
                .orElseThrow (() -> new FrameworkError(format (ELEMENT_NOT_FOUND.getMessageText (), locator.getName (),
                    getSession ().getPlatformType ())));
        }
        return elements.get (locator.getIndex ());
    }

    /**
     * Find all elements on UI.
     *
     * @param locator {@link Locator} to find elements
     * @param waitStrategy {@link WaitStrategy} for finding the element
     *
     * @return {@link List} of {@link WebElement}
     */
    public static List<WebElement> finds (final Locator locator, final WaitStrategy waitStrategy) {
        LOGGER.traceEntry ();
        final var driver = getSession ().getDriver ();
        final List<WebElement> elements;
        if (locator.getParent () != null) {
            final var parent = find (locator.getParent (), waitStrategy);
            elements = finds (driver, parent, locator);
        } else {
            waitForElement (locator, waitStrategy);
            elements = finds (driver, locator);
        }
        return LOGGER.traceExit (elements);
    }

    private static <D extends WebDriver> List<WebElement> finds (final D driver, final WebElement parent,
        final Locator locator) {
        LOGGER.traceEntry ();
        final var platformLocator = locator.getLocator ();
        if (platformLocator == null) {
            throwError (ELEMENT_NOT_FOUND, locator.getName (), getSession ().getPlatformType ());
        }
        return LOGGER.traceExit (
            parent != null ? parent.findElements (locator.getLocator ()) : driver.findElements (locator.getLocator ()));
    }

    private static <D extends WebDriver> List<WebElement> finds (final D driver, final Locator locator) {
        LOGGER.traceEntry ();
        return LOGGER.traceExit (finds (driver, null, locator));
    }

    private static void waitForElement (final Locator locator, final WaitStrategy waitStrategy) {
        try {
            final var wait = getSession ().getWait ();
            switch (waitStrategy) {
                case CLICKABLE:
                    wait.until (elementToBeClickable (locator.getLocator ()));
                    break;
                case VISIBLE:
                default:
                    wait.until (visibilityOfElementLocated (locator.getLocator ()));
            }
        } catch (final TimeoutException e) {
            handleAndThrow (ELEMENT_NOT_FOUND, e, locator.getName (), getSession ().getPlatformType ());
        }
    }

    private ElementFinder () {
        // Intentionally left blank
    }
}
