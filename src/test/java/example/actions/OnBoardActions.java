package example.actions;

import org.example.enums.PlatformType;

import static org.example.actions.elements.FingerActions.withFinger;
import static org.example.sessions.ParallelSession.getSession;
import static example.pages.OnBoardPage.onBoardPage;

public class OnBoardActions {

    private final PlatformType platformType;

    public OnBoardActions() {
        this.platformType = getSession().getPlatformType();
    }

    public void enterPin() {
        withFinger(onBoardPage().getActiveazaBtn()).tap();
    }
}
