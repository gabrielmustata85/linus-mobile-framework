package saucedemo.actions;

import org.example.enums.PlatformType;

import static java.text.MessageFormat.format;
import static org.example.actions.drivers.NavigateActions.navigate;
import static org.example.actions.drivers.WindowActions.onWindow;
import static org.example.actions.elements.ClickableActions.withMouse;
import static org.example.actions.elements.ElementActions.onElement;
import static org.example.actions.elements.TextBoxActions.onTextBox;
import static org.example.enums.PlatformType.WEB;
import static org.example.sessions.ParallelSession.getSession;
import static saucedemo.pages.HomePage.homePage;
import static saucedemo.pages.LoginPage.loginPage;

public class SauceDemoActions {
    private static final String       URL = "https://www.saucedemo.com";
    private final PlatformType platformType;

    public SauceDemoActions () {
        this.platformType = getSession ().getPlatformType ();
    }

    public void verifyLogin (final String userName, final String password) {
        verifyNavigateToSite ();
        onTextBox (loginPage ().getUsername ()).enterText (userName);
        onTextBox (loginPage ().getPassword ()).enterText (password);
        withMouse (loginPage ().getLoginButton ()).click ();
        verifyLoggedIn ();
    }

    public void verifySignOut () {
        withMouse (homePage ().getMenuButton ()).click ();
        withMouse (homePage ().getLogout ()).click ();
        if (this.platformType == WEB) {
            navigate ().verifyUrl ()
                .startsWith (URL);
        }
        onElement (loginPage ().getUsername ()).verifyIsDisplayed ()
            .isTrue ();
    }

    private void verifyLoggedIn () {
        if (this.platformType == WEB) {
            navigate ().verifyUrl ()
                .isEqualTo (format ("{0}/inventory.html", URL));
            onWindow ().verifyTitle ()
                .isEqualTo ("Swag Labs");
        }
        onElement (homePage ().getMenuButton ()).verifyIsDisplayed ()
            .isTrue ();
        onElement (homePage ().getMenuButton ()).verifyIsEnabled ()
            .isTrue ();
    }

    private void verifyNavigateToSite () {
        if (this.platformType == WEB) {
            navigate ().to (URL);
            navigate ().verifyUrl ()
                .startsWith (URL);
        }
    }

}
