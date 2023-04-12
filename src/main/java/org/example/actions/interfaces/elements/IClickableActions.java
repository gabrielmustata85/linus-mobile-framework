package org.example.actions.interfaces.elements;

/**
 * All Clickable actions
 *
 */
public interface IClickableActions extends IFingersActions {
    /**
     * Click on element
     */
    void click ();

    /**
     * LongPress on element
     */
    void clickAndHold ();

    /**
     * DoubleClick on element
     */
    void doubleClick ();

    /**
     * Hover on element
     */
    void hover ();

    /**
     * RightClick on element
     */
    void rightClick ();

    /**
     * Submit the element.
     */
    void submit ();
}
