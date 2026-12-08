package Tests;

import com.tfp.config.Config;
import com.tfp.pages.MyAccountPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountNavigationTests extends PortalBaseTest {

    private MyAccountPage openSectionAndExpect(String section, String urlPart) {
        MyAccountPage account = new MyAccountPage(driver).openPage();
        account.openSection(section);
        account.waitForUrlContains(urlPart);
        Assert.assertTrue(account.currentUrl().contains(urlPart), section + " should open the " + urlPart + " page");
        Assert.assertFalse(account.showsErrorPage(), "No error or broken page should appear");
        return account;
    }

    @Test(description = "TFP-121: Verify navigation to Payment Methods")
    public void TFP121_navigateToPaymentMethods() {
        openSectionAndExpect("Payment Methods", "payment_method");
    }

    @Test(description = "TFP-122: Verify navigation to Your Invoices")
    public void TFP122_navigateToInvoices() {
        openSectionAndExpect("Your Invoices", "/my/invoices");
    }

    @Test(description = "TFP-123: Verify navigation to Your Orders")
    public void TFP123_navigateToOrders() {
        openSectionAndExpect("Your Orders", "/my/orders");
    }

    @Test(description = "TFP-124: Verify navigation to Addresses")
    public void TFP124_navigateToAddresses() {
        openSectionAndExpect("Addresses", "/my/addresses");
    }

    @Test(description = "TFP-125: Verify navigation to Connection & Security")
    public void TFP125_navigateToConnectionAndSecurity() {
        openSectionAndExpect("Connection & Security", "/my/security");
    }

    @Test(description = "TFP-126: Verify navigation to Subscribed Newsletters")
    public void TFP126_navigateToSubscribedNewsletters() {
        MyAccountPage account = new MyAccountPage(driver).openPage();
        account.openSection("Subscribed Newsletters");

        Assert.assertTrue(account.bodyText().toLowerCase().contains("newsletter"),
                "The newsletter subscription page should be displayed");
        Assert.assertFalse(account.showsErrorPage(), "No error or broken page should appear");
    }

    @Test(description = "TFP-127: Verify that My Account displays the logged-in user's information")
    public void TFP127_displaysLoggedInUserInformation() {
        MyAccountPage account = new MyAccountPage(driver);
        account.open("/my/account");
        String email = driver.findElement(By.cssSelector("input[name='email']")).getAttribute("value");

        Assert.assertFalse(email == null || email.isBlank(), "The account email should be displayed");
        if (Config.user().contains("@")) {
            Assert.assertEquals(email.toLowerCase(), Config.user().toLowerCase(), "Email should match the logged-in user");
        }
        String name = driver.findElement(By.cssSelector("input[name='name']")).getAttribute("value");
        Assert.assertFalse(name == null || name.isBlank(), "The account name should be displayed");
    }

    @Test(description = "TFP-128: Verify My Account page after refreshing")
    public void TFP128_myAccountAfterRefresh() {
        MyAccountPage account = new MyAccountPage(driver).openPage();
        int before = account.sectionCount();
        driver.navigate().refresh();

        Assert.assertTrue(account.isLoaded(), "My Account should reload successfully");
        Assert.assertEquals(account.sectionCount(), before, "All sections should remain visible");
        Assert.assertFalse(account.showsErrorPage(), "No blank or broken page should appear");
    }
}
