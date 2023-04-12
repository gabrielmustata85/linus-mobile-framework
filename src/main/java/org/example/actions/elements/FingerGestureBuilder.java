package org.example.actions.elements;

import lombok.Builder;
import org.example.builders.Locator;
import org.example.enums.SwipeDirection;
import org.example.enums.WaitStrategy;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.function.BiFunction;

import static java.time.Duration.ZERO;
import static java.time.Duration.ofMillis;
import static org.example.actions.drivers.WindowActions.onWindow;
import static org.example.actions.elements.ElementFinder.find;
import static org.example.enums.Message.ELEMENT_CANNOT_BE_NULL;
import static org.example.enums.Message.INVALID_SWIPE_DISTANCE;
import static org.example.enums.SwipeDirection.DOWN;
import static org.example.sessions.ParallelSession.getSession;
import static org.example.util.ErrorHandler.requireNonNull;
import static org.example.util.ErrorHandler.throwError;
import static org.openqa.selenium.interactions.PointerInput.Kind.TOUCH;
import static org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;

/**
 * Class handling all the finger gestures for Mobile.
 *
 */
@Builder (builderMethodName = "init")
final class FingerGestureBuilder {
    private static final Dimension SCREEN_SIZE = onWindow ().viewportSize ();

    @Builder.Default
    private SwipeDirection direction = DOWN;
    private Locator element;
    @Builder.Default
    private       int                 index     = 0;
    @Builder.Default
    private       String              name      = "Finger";
    private final Duration            stepWait  = ofMillis (600);
    private       Locator             targetElement;
    private final PointerInput.Origin viewport  = viewport ();

    Sequence swipe () {
        return composeSequence ((finger, steps) -> {
            final var start = getSwipeStartPosition ();
            final var end = getSwipeEndPosition ();
            steps.addAction (finger.createPointerMove (ZERO, this.viewport, start.getX (), start.getY ()));
            steps.addAction (finger.createPointerDown (LEFT.asArg ()));
            steps.addAction (finger.createPointerMove (this.stepWait, this.viewport, end.getX (), end.getY ()));
            steps.addAction (finger.createPointerUp (LEFT.asArg ()));
            return steps;
        });
    }

    Sequence tapOn () {
        return composeSequence ((finger, steps) -> {
            final var start = getElementCenter (this.element);
            steps.addAction (finger.createPointerMove (this.stepWait, this.viewport, start.getX (), start.getY ()));
            steps.addAction (finger.createPointerDown (LEFT.asArg ()));
            steps.addAction (finger.createPointerUp (LEFT.asArg ()));
            return steps;
        });
    }

    private Sequence composeSequence (final BiFunction<PointerInput, Sequence, Sequence> steps) {
        final var finger = new PointerInput (TOUCH, this.name);
        final var sequence = new Sequence (finger, this.index);
        return steps.apply (finger, sequence);
    }

    private Point getElementCenter (final Locator element) {
        final var webElement = find (requireNonNull (element, ELEMENT_CANNOT_BE_NULL), WaitStrategy.CLICKABLE);
        final var location = webElement.getLocation ();
        final var size = webElement.getSize ();
        final var x = location.getX () + (size.getWidth () / 2);
        final var y = location.getY () + (size.getHeight () / 2);
        return new Point (x, y);
    }

    private Point getScreenCenter () {
        final var x = SCREEN_SIZE.getWidth () / 2;
        final var y = SCREEN_SIZE.getHeight () / 2;
        return new Point (x, y);
    }

    private Point getSwipeEndPosition () {
        if (this.targetElement != null) {
            return getElementCenter (this.targetElement);
        }
        final var distance = getSession ().getMobileSetting ()
            .getDevice ()
            .getSwipe ()
            .getDistance ();
        if (distance <= 0 || distance >= 100) {
            throwError (INVALID_SWIPE_DISTANCE);
        }
        var location = new Point (0, 0);
        if (this.element != null) {
            final var webElement = find (this.element, WaitStrategy.CLICKABLE);
            location = webElement.getLocation ();
        }
        final var start = getSwipeStartPosition ();
        final var x = start.getX () + location.getX () + ((start.getX () * this.direction.getX () * distance) / 100);
        final var y = start.getY () + location.getY () + ((start.getY () * this.direction.getY () * distance) / 100);

        return new Point (x, y);
    }

    private Point getSwipeStartPosition () {
        if (this.element != null) {
            return getElementCenter (this.element);
        }
        return getScreenCenter ();
    }
}
