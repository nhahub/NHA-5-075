package Tests;

import base.BaseTest;
import pages.TopBarPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {
    private TopBarPage topBarPage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional("") String browser) {
        String selectedBrowser = browser.isBlank() ? System.getProperty("browser", "edge") : browser;
        startBrowserFor(selectedBrowser);
        if (!selectedBrowser.trim().equalsIgnoreCase("chrome-headless")) {
            driver.manage().window().maximize();
        }
        driver.get(DEMO_URL);
        topBarPage = new TopBarPage(driver);
        topBarPage.waitForBackOffice();
    }

    @Test
    public void logoutFromUserMenu() {
        topBarPage.openUserMenu();
        Assert.assertTrue(topBarPage.isLogoutDisplayed(),
                "Log out is not visible in the user menu");
        topBarPage.clickLogout();
        topBarPage.waitForLoginPage();
        Assert.assertTrue(topBarPage.isLoginPageDisplayed(),
                "the login page is not shown after Log out");
        Assert.assertFalse(topBarPage.isTopBarDisplayed(),
                "the top bar is still visible after Log out");
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        closeBrowser();
    }
}
