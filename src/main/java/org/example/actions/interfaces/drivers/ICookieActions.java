package org.example.actions.interfaces.drivers;

import org.openqa.selenium.Cookie;

import java.util.List;

/**
 * All cookies related actions
 *
 */
public interface ICookieActions {
    /**
     * Gets a particular cookie from browser.
     *
     * @param name Cookie name
     *
     * @return {@link Cookie}
     */
    Cookie cookie (final String name);

    /**
     * Gets all the browser cookies.
     *
     * @return List of cookie names.
     */
    List<String> cookies ();

    /**
     * Deletes browser cookie.
     *
     * @param name cookie name
     */
    void delete (final String name);

    /**
     * Deletes all browser cookies.
     */
    void deleteAll ();
}
