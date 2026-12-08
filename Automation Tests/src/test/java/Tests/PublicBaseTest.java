package Tests;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public abstract class PublicBaseTest extends base.BaseTest {

    @BeforeMethod
    public void setUp() {
        driver = DemoSession.driver();
        DemoSession.logout();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            DemoSession.saveScreenshot(result.getMethod().getMethodName());
        }
    }

    @AfterSuite(alwaysRun = true)
    public void closeDemoSession() {
        DemoSession.quit();
    }
}
