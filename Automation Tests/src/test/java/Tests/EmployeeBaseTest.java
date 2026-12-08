package Tests;

import com.tfp.config.Config;
import com.tfp.pages.BackendPage;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public abstract class EmployeeBaseTest extends base.BaseTest {
    protected BackendPage backend;

    @BeforeMethod
    public void setUp() {
        driver = DemoSession.driver();
        DemoSession.loginAs(Config.adminUser(), Config.adminPassword());
        backend = new BackendPage(driver);
        backend.restoreWebClient();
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
