package org.example.actions.drivers;

import org.apache.logging.log4j.Logger;
import org.example.actions.interfaces.drivers.ICookieActions;
import org.openqa.selenium.Cookie;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.Collections.emptyList;
import static org.apache.logging.log4j.LogManager.getLogger;
import static org.example.actions.CommonActions.getDriverAttribute;
import static org.example.actions.CommonActions.performDriverAction;

/**
 * Class with all methods to handle cookies
 *
 */
public class CookieActions implements ICookieActions {
    private static final ICookieActions COOKIE_ACTIONS = new CookieActions ();
    private static final Logger         LOGGER         = getLogger ();

    /**
     * Handles all cookies related actions
     *
     * @return {@link ICookieActions} instance object
     */
    public static ICookieActions withCookies () {
        return COOKIE_ACTIONS;
    }

    @Override
    public Cookie cookie (final String name) {
        LOGGER.traceEntry ();
        return getDriverAttribute (driver -> driver.manage ()
            .getCookieNamed (name), null);
    }

    @Override
    public List<String> cookies () {
        LOGGER.traceEntry ();
        return getDriverAttribute (driver -> driver.manage ()
            .getCookies ()
            .stream ()
            .map (Cookie::getName)
            .collect (Collectors.toList ()), emptyList ());
    }

    @Override
    public void delete (final String name) {
        LOGGER.traceEntry ();
        performDriverAction (driver -> driver.manage ()
            .deleteCookieNamed (name));
        LOGGER.traceExit ();
    }

    @Override
    public void deleteAll () {
        LOGGER.traceEntry ();
        performDriverAction (driver -> driver.manage ()
            .deleteAllCookies ());
        LOGGER.traceExit ();
    }
}
