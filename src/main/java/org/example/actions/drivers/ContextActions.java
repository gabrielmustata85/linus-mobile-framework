package org.example.actions.drivers;

import io.appium.java_client.remote.SupportsContextSwitching;
import org.apache.logging.log4j.Logger;
import org.example.actions.interfaces.drivers.IContextActions;

import java.util.ArrayList;
import java.util.List;

import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.CommonActions.getDriverAttribute;
import static org.example.actions.CommonActions.performDriverAction;
import static org.example.actions.drivers.DriverActions.withDriver;
import static org.example.enums.ApplicationType.HYBRID;
import static org.example.enums.Message.CONTEXT_SWITCHING_NOT_ALLOWED;
import static org.example.sessions.ParallelSession.getSession;
import static org.example.util.ErrorHandler.throwError;

/**
 * Handles Contexts
 *
 */
public class ContextActions implements IContextActions {
    private static final IContextActions CONTEXT_ACTIONS = new ContextActions ();
    private static final Logger          LOGGER          = getLogger ();

    /**
     * Handles all context related actions
     *
     * @return {@link IContextActions} instance object
     */
    public static IContextActions withContext () {
        return CONTEXT_ACTIONS;
    }

    @Override
    public List<String> contexts () {
        LOGGER.traceEntry ();
        LOGGER.info ("Getting All available context names...");
        return getDriverAttribute ((SupportsContextSwitching d) -> new ArrayList<> (d.getContextHandles ()), null);
    }

    @Override
    public String currentContext () {
        LOGGER.traceEntry ();
        LOGGER.info ("Getting current context name...");
        return getDriverAttribute (SupportsContextSwitching::getContext, null);
    }

    @Override
    public void switchToNative () {
        LOGGER.traceEntry ();
        LOGGER.info ("Switching context to NATIVE_APP...");
        switchToWebView ("NATIVE_APP");
        LOGGER.traceExit ();
    }

    @Override
    public void switchToWebView (final String contextName) {
        LOGGER.traceEntry ();
        LOGGER.info ("Switching context to [{}]...", contextName);
        final var applicationType = getSession ().getMobileSetting ()
            .getDevice ()
            .getApplication ()
            .getType ();
        if (applicationType != HYBRID) {
            throwError (CONTEXT_SWITCHING_NOT_ALLOWED, applicationType);
        }
        performDriverAction ((SupportsContextSwitching d) -> d.context (contextName));
        LOGGER.traceExit ();
    }

    @Override
    public void switchToWebView () {
        LOGGER.traceEntry ();
        LOGGER.info ("Switching context to first Web view...");
        withDriver ().waitUntil (d -> contexts ().size () > 1);
        final var webContext = contexts ().stream ()
            .filter (c -> !c.equals ("NATIVE_APP"))
            .findFirst ();
        webContext.ifPresent (this::switchToWebView);
        LOGGER.traceExit ();
    }
}
