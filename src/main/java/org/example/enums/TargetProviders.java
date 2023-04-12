package org.example.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import static org.example.enums.Protocol.*;

/**
 * Supported cloud providers.
 */
@Getter
@AllArgsConstructor
public enum TargetProviders {
    /**
     * BrowserStack.
     */
    BROWSER_STACK ("hub-cloud.browserstack.com", HTTPS),
    /**
     * None.
     */
    LOCAL ("127.0.0.1", HTTP),
    /**
     * Lambda Test for Web.
     */
    LAMBDA_TEST_WEB ("hub.lambdatest.com", HTTPS),
    /**
     * Lambda Test for Mobile.
     */
    LAMBDA_TEST_MOBILE ("mobile-hub.lambdatest.com", HTTPS);

    private final String   host;
    private final Protocol protocol;
}
