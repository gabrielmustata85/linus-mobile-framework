package example;

import org.example.enums.PlatformType;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import example.actions.OnBoardActions;

import static org.example.actions.drivers.DriverActions.withDriver;
import static org.example.manager.DriverManager.closeDriver;
import static org.example.manager.DriverManager.createDriver;

public class OnBoardTest {

    private OnBoardActions onBoardActions;

    @BeforeClass(description = "Setup test class", alwaysRun = true)
    @Parameters({"platformType", "driverKey"})
    public void setupTestClass(final PlatformType platformType, final String driverKey) {
        createDriver(platformType, driverKey);
        this.onBoardActions = new OnBoardActions();
    }

    @AfterClass(description = "Tear down test class", alwaysRun = true)
    public void tearDownTestClass () {
        withDriver ().saveLogs ();
        closeDriver ();
    }

    @Test
    public void tapBtn(){
      this.onBoardActions.enterPin();
    }
}
