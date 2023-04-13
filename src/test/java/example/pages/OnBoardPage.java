package example.pages;

import lombok.Getter;
import org.example.builders.Locator;

import static io.appium.java_client.AppiumBy.accessibilityId;
import static org.openqa.selenium.By.id;

@Getter
public class OnBoardPage {

    private static final OnBoardPage ON_BOARD_PAGE = new OnBoardPage();

    public static OnBoardPage onBoardPage() {
        return ON_BOARD_PAGE;
    }

    private final Locator activeazaBtn = Locator.buildLocator().web(id("login-button"))
            .android(accessibilityId("test-LOGIN"))
            .ios(accessibilityId("test-LOGIN"))
            .name("Login Button")
            .build();
}
