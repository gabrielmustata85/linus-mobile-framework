package org.example.actions.interfaces.drivers;

import com.google.common.truth.StringSubject;

/**
 * All navigation related actions
 *
 */
public interface INavigateActions {
    /**
     * Navigate back to previous page on browser.
     */
    void back ();

    /**
     * Navigate forward to next page on browser.
     */
    void forward ();

    /**
     * Get current url of the browser.
     *
     * @return current url of the browser
     */
    String getUrl ();

    /**
     * Refreshes browser page.
     */
    void refresh ();

    /**
     * Navigate to url on browser.
     *
     * @param url url to navigate to
     */
    void to (final String url);

    /**
     * Verify browser url.
     *
     * @return {@link StringSubject} to verify browser url
     */
    StringSubject verifyUrl ();
}
