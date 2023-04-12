package org.example.actions.elements;

import com.google.common.truth.BooleanSubject;
import com.google.common.truth.StringSubject;
import org.apache.logging.log4j.Logger;
import org.example.actions.interfaces.elements.IElementActions;
import org.example.builders.Locator;
import org.example.config.ui.mobile.device.SwipeSetting;
import org.openqa.selenium.WebElement;

import static com.google.common.truth.Truth.assertThat;
import static org.apache.commons.lang3.StringUtils.EMPTY;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.CommonActions.getElementAttribute;
import static org.example.actions.CommonActions.performElementAction;
import static org.example.actions.drivers.DriverActions.withDriver;
import static org.example.enums.PlatformType.WEB;
import static org.example.sessions.ParallelSession.getSession;

/**
 * Perform element specific actions.
 *
 */
public class ElementActions implements IElementActions {
    private static final Logger LOGGER = getLogger ();

    /**
     * Handle all other element actions
     *
     * @param locator Locator of the element
     *
     * @return {@link IElementActions} instance objects
     */
    public static IElementActions onElement (final Locator locator) {
        return new ElementActions (locator);
    }

    protected final Locator      locator;
    protected SwipeSetting swipeSetting;

    ElementActions (final Locator locator) {
        this.locator = locator;
        if (getSession ().getPlatformType () != WEB) {
            this.swipeSetting = getSession ().getMobileSetting ()
                .getDevice ()
                .getSwipe ();
        }
    }

    @Override
    public void clear () {
        LOGGER.traceEntry ();
        LOGGER.info ("Clearing element located by: {}", this.locator.getName ());
        performElementAction (WebElement::clear, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public String getAttribute (final String attribute) {
        LOGGER.traceEntry ();
        LOGGER.info ("Getting attribute: {} of element located by: {}", attribute, this.locator.getName ());
        LOGGER.traceExit ();
        return getElementAttribute (e -> e.getAttribute (attribute), this.locator, EMPTY);
    }

    @Override
    public String getStyle (final String styleName) {
        LOGGER.traceEntry ();
        LOGGER.info ("Getting attribute: {} of element located by: {}", styleName, this.locator.getName ());
        LOGGER.traceExit ();
        return getElementAttribute (e -> e.getCssValue (styleName), this.locator, EMPTY);
    }

    @Override
    public String getText () {
        LOGGER.traceEntry ();
        LOGGER.info ("Getting text of element located by: {}", this.locator.getName ());
        return LOGGER.traceExit (getElementAttribute (WebElement::getText, this.locator, EMPTY));
    }

    @Override
    public boolean isDisplayed () {
        LOGGER.traceEntry ();
        LOGGER.info ("Checking if element located by: {} is displayed", this.locator.getName ());
        return LOGGER.traceExit (getElementAttribute (WebElement::isDisplayed, this.locator, false));
    }

    @Override
    public boolean isEnabled () {
        LOGGER.traceEntry ();
        LOGGER.info ("Checking if element located by: {} is enabled", this.locator.getName ());
        return LOGGER.traceExit (getElementAttribute (WebElement::isEnabled, this.locator, false));
    }

    @Override
    public boolean isSelected () {
        LOGGER.traceEntry ();
        LOGGER.info ("Checking if element located by: {} is selected", this.locator.getName ());
        return LOGGER.traceExit (getElementAttribute (WebElement::isSelected, this.locator, false));
    }

    @Override
    public void scrollIntoView () {
        LOGGER.info ("Scrolling element located by: [{}] into view", this.locator.getName ());
        performElementAction (e -> withDriver ().executeScript ("arguments[0].scrollIntoView(true);", e), this.locator);
    }

    @Override
    public StringSubject verifyAttribute (final String attribute) {
        LOGGER.traceEntry ();
        LOGGER.info ("Verifying attribute of {}", this.locator.getName ());
        LOGGER.traceExit ();
        return assertThat (getAttribute (attribute));
    }

    @Override
    public BooleanSubject verifyIsDisplayed () {
        LOGGER.traceEntry ();
        LOGGER.info ("Verifying element {} is displayed", this.locator.getName ());
        LOGGER.traceExit ();
        return assertThat (isDisplayed ());
    }

    @Override
    public BooleanSubject verifyIsEnabled () {
        LOGGER.traceEntry ();
        LOGGER.info ("Verifying element {} is enabled", this.locator.getName ());
        LOGGER.traceExit ();
        return assertThat (isEnabled ());
    }

    @Override
    public BooleanSubject verifyIsSelected () {
        LOGGER.traceEntry ();
        LOGGER.info ("Verifying element {} is selected", this.locator.getName ());
        LOGGER.traceExit ();
        return assertThat (isSelected ());
    }

    @Override
    public StringSubject verifyStyle (final String styleName) {
        LOGGER.traceEntry ();
        LOGGER.info ("Verifying style of {}", this.locator.getName ());
        LOGGER.traceExit ();
        return assertThat (getStyle (styleName));
    }

    @Override
    public StringSubject verifyText () {
        LOGGER.traceEntry ();
        LOGGER.info ("Verifying text of {}", this.locator.getName ());
        LOGGER.traceExit ();
        return assertThat (getText ());
    }
}
