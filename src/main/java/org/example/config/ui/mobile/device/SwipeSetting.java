package org.example.config.ui.mobile.device;

import lombok.Data;

/**
 * Swipe related settings
 */
@Data
public class SwipeSetting {
    private int distance           = 25;
    private int maxSwipeUntilFound = 5;
}
