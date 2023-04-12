package org.example.builders;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.function.Predicate;

import static org.example.sessions.ParallelSession.getSession;


/**
 * UI application locator.
 */
@ToString
@Getter
@Builder (builderMethodName = "buildLocator")
public class Locator {
    private By                    android;
    private Predicate<WebElement> filter;
    private int                   index;
    private By                    ios;
    @NotNull
    private String                name;
    private Locator               parent;
    private By                    web;

    /**
     * Gets the platform specific locator
     *
     * @return Locator for the element
     */
    public By getLocator () {
        switch (getSession ().getPlatformType ()) {
            case ANDROID:
                return this.android;
            case IOS:
                return this.ios;
        }
        return null;
    }
}
