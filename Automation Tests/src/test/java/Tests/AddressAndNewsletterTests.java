package Tests;

import com.tfp.pages.AddressesPage;
import com.tfp.pages.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddressAndNewsletterTests extends PortalBaseTest {

    private AddressesPage openAddForm() {
        AddressesPage page = new AddressesPage(driver).openPage();
        page.clickAddAddress();
        return page;
    }

    @Test(description = "TFP-229: Verify that the Addresses page opens")
    public void TFP229_addressesPageOpens() {
        AddressesPage page = new AddressesPage(driver).openPage();

        Assert.assertTrue(page.Open(), "The Addresses page should open");
        Assert.assertTrue(page.bodyText().toLowerCase().contains("add address"), "The add address option should be displayed");
        Assert.assertFalse(page.showsErrorPage(), "No errors should appear");
    }

    @Test(description = "TFP-230: Verify that saved addresses are displayed")
    public void TFP230_savedAddressesDisplayed() {
        AddressesPage page = new AddressesPage(driver).openPage();

        Assert.assertTrue(page.addressCount() > 0, "Precondition: the user needs at least one saved address");
        Assert.assertFalse(page.showsErrorPage(), "No errors should appear");
    }

    @Test(description = "TFP-234: Verify adding an address with an invalid email address")
    public void TFP234_invalidEmail() {
        AddressesPage page = openAddForm();
        page.fill("name", "Test User");
        page.fill("email", "userexample.com");
        page.fill("phone", "+201000000000");
        page.submitForm();

        Assert.assertTrue(page.isFormStillDisplayed(), "The user should remain on the address form");
        Assert.assertFalse(page.fill("email", "The invalid email should be rejected"));
    }

    @Test(description = "TFP-235: Verify adding an address with an invalid phone number")
    public void TFP235_invalidPhone() {
        AddressesPage page = openAddForm();
        page.fill("name", "Test User");
        page.fill("email", "test.user@example.com");
        page.fill("phone", "abc123");
        page.submitForm();

        Assert.assertTrue(page.isFormStillDisplayed(), "The address should not be saved");
        Assert.assertTrue(page.invalidFieldCount() > 0, "A validation message should be displayed");
    }

    @Test(description = "TFP-242: Verify that the user's subscription status is displayed")
    public void TFP242_subscriptionStatusDisplayed() {
        MyAccountPage account = new MyAccountPage(driver).openPage();
        account.openSection("Subscribed Newsletters");

        Assert.assertTrue(account.bodyText().toLowerCase().contains("subscri"), "A subscription status should be displayed");
        Assert.assertFalse(account.showsErrorPage(), "No errors should appear");
    }
}
