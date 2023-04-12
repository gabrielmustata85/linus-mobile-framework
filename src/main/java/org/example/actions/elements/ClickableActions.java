package org.example.actions.elements;

import org.apache.logging.log4j.Logger;
import org.example.actions.interfaces.elements.IClickableActions;
import org.example.builders.Locator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.CommonActions.performElementAction;
import static org.example.actions.elements.ElementFinder.find;
import static org.example.enums.PlatformType.WEB;
import static org.example.enums.WaitStrategy.CLICKABLE;
import static org.example.sessions.ParallelSession.getSession;

/**
 * Handles all mouse related actions
 *
 */
public class ClickableActions extends FingersActions implements IClickableActions {
    private static final Logger LOGGER = getLogger ();

    /**
     * Handles all mouse related actions.
     *
     * @param locator Locator of the elements.
     *
     * @return {@link IClickableActions} instance object
     */
    public static IClickableActions withMouse (final Locator locator) {
        return new ClickableActions (locator);
    }

    ClickableActions (final Locator locator) {
        super (locator);
    }

    @Override
    public void click () {
        LOGGER.traceEntry ();
        LOGGER.info ("Clicking on element: {}", this.locator.getName ());
        if (getSession ().getPlatformType () == WEB) {
            scrollIntoView ();
            performElementAction (WebElement::click, this.locator);
        } else {
            tap ();
        }
        LOGGER.traceExit ();
    }

    @Override
    public void clickAndHold () {
        LOGGER.traceEntry ();
        LOGGER.info ("Click and hold on element: {}", this.locator.getName ());
        performElementAction ((driver, element) -> {
            final var actions = new Actions (driver);
            actions.clickAndHold (element)
                .perform ();
        }, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public void doubleClick () {
        LOGGER.traceEntry ();
        LOGGER.info ("Double Click on element: {}", this.locator.getName ());
        performElementAction ((driver, element) -> {
            final var actions = new Actions (driver);
            actions.doubleClick (element)
                .perform ();
        }, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public void dragTo (final Locator destination) {
        LOGGER.traceEntry ();
        LOGGER.info ("Drag and Drop on element: {} , {}", this.locator.getName (), destination.getName ());
        performElementAction ((driver, element) -> {
            final var actions = new Actions (driver);
            actions.dragAndDrop (element, find (destination, CLICKABLE))
                .perform ();
        }, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public void hover () {
        LOGGER.traceEntry ();
        LOGGER.info ("Hover on element: {}", this.locator.getName ());
        performElementAction ((driver, element) -> {
            final var actions = new Actions (driver);
            actions.moveToElement (element)
                .perform ();
        }, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public void rightClick () {
        LOGGER.traceEntry ();
        LOGGER.info ("Right Click on element: {}", this.locator.getName ());
        performElementAction ((driver, element) -> {
            final var actions = new Actions (driver);
            actions.contextClick (element)
                .perform ();
        }, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public void submit () {
        LOGGER.traceEntry ();
        LOGGER.info ("Submitting element located by: {}", this.locator.getName ());
        performElementAction (WebElement::submit, this.locator);
        LOGGER.traceExit ();
    }
}
