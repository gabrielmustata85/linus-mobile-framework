package org.example.actions.elements;

import io.appium.java_client.HasOnScreenKeyboard;
import io.appium.java_client.HidesKeyboard;
import org.apache.logging.log4j.Logger;
import org.example.actions.interfaces.elements.ITextBoxActions;
import org.example.builders.Locator;

import static java.util.Arrays.stream;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.CommonActions.*;
import static org.example.enums.Message.NO_KEYBOARD_ERROR;
import static org.example.enums.PlatformType.IOS;
import static org.example.enums.PlatformType.WEB;
import static org.example.sessions.ParallelSession.getSession;
import static org.example.util.ErrorHandler.throwError;
import static org.openqa.selenium.Keys.chord;

/**
 * All text box related actions
 *
 */
public class TextBoxActions extends ClickableActions implements ITextBoxActions {
    private static final Logger LOGGER = getLogger ();

    /**
     * Gets instance for text box actions class
     *
     * @param locator Locator of the element
     *
     * @return Instance of Text box actions class
     */
    public static ITextBoxActions onTextBox (final Locator locator) {
        return new TextBoxActions (locator);
    }

    TextBoxActions (final Locator locator) {
        super (locator);
    }

    @Override
    public void enterText (final String text) {
        LOGGER.traceEntry ();
        LOGGER.info ("Entering text {} to element {}", text, this.locator.getName ());
        performElementAction (e -> {
            e.sendKeys (text);
            if (getSession ().getPlatformType () == IOS) {
                e.sendKeys ("\n");
            }
        }, this.locator);
        LOGGER.traceExit ();
    }

    @Override
    public void hideKeyboard () {
        final var platform = getSession ().getPlatformType ();
        if (platform == WEB) {
            throwError (NO_KEYBOARD_ERROR);
        }
        if (isKeyboardVisible ()) {
            performDriverAction (HidesKeyboard::hideKeyboard);
        }
    }

    @Override
    public boolean isKeyboardVisible () {
        final var platform = getSession ().getPlatformType ();
        if (platform == WEB) {
            throwError (NO_KEYBOARD_ERROR);
        }
        return getDriverAttribute (HasOnScreenKeyboard::isKeyboardShown, false);
    }

    @Override
    public void pressKey (final CharSequence... keys) {
        LOGGER.traceEntry ();
        stream (keys).forEach (key -> LOGGER.info ("Pressing key {} in element {}", key, this.locator.getName ()));
        performElementAction (e -> e.sendKeys (chord (keys)), this.locator);
        LOGGER.traceExit ();
    }
}
