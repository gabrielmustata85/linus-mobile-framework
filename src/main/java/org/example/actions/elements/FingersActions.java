package org.example.actions.elements;

import org.example.actions.interfaces.elements.IFingersActions;
import org.example.builders.Locator;

/**
 * Handles all multi-fingers related actions
 *
 */
public class FingersActions extends FingerActions implements IFingersActions {
    /**
     * Handles all multi-fingers related actions
     *
     * @param locator Locator of the element
     *
     * @return {@link IFingersActions} instance object
     */
    public static IFingersActions withFingers (final Locator locator) {
        return new FingersActions (locator);
    }

    FingersActions (final Locator locator) {
        super (locator);
    }

    @Override
    public void zoomIn () {
        // TODO: need to implement.
    }

    @Override
    public void zoomOut () {
        // TODO: need to implement.
    }
}
