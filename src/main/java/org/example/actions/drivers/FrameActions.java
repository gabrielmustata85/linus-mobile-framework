package org.example.actions.drivers;

import org.apache.logging.log4j.Logger;
import org.example.actions.interfaces.drivers.IFrameActions;

import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.CommonActions.performDriverAction;

/**
 * Handle all frame related actions
 *
 */
public class FrameActions implements IFrameActions {
    private static final IFrameActions FRAME_ACTIONS = new FrameActions ();
    private static final Logger        LOGGER        = getLogger ();

    /**
     * Handles all frames related actions
     *
     * @return {@link IFrameActions} instance object
     */
    public static IFrameActions onFrame () {
        return FRAME_ACTIONS;
    }

    @Override
    public void switchTo (final String frameName) {
        LOGGER.traceEntry ();
        LOGGER.info ("Switching to frame: {}", frameName);
        performDriverAction (driver -> driver.switchTo ()
            .frame (frameName));
        LOGGER.traceExit ();
    }

    @Override
    public void switchTo (final int index) {
        LOGGER.traceEntry ();
        LOGGER.info ("Switching to frame index: {}", index);
        performDriverAction (driver -> driver.switchTo ()
            .frame (index));
        LOGGER.traceExit ();
    }

    @Override
    public void switchToParent () {
        LOGGER.traceEntry ();
        LOGGER.info ("Switching to main frame...");
        performDriverAction (driver -> driver.switchTo ()
            .parentFrame ());
        LOGGER.traceExit ();
    }
}
