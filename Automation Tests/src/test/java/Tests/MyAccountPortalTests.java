package Tests;

import com.tfp.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class MyAccountPortalTests extends PortalBaseTest {

    @Test(description = "TFP-119: Verify that the My Account page loads successfully")
    public void TFP119_myAccountPageLoads() {
        MyAccountPage account = new MyAccountPage(driver).openPage();

        Assert.assertTrue(account.isLoaded(), "My Account page should be displayed");
        Assert.assertTrue(account.sectionCount() > 0, "At least one account section should be displayed");
        Assert.assertFalse(account.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-130: Verify that the Payment Methods page opens")
    public void TFP130_paymentMethodsPageOpens() {
        new MyAccountPage(driver).openPage().openSection("Payment Methods");

        PaymentMethodsPage page = new PaymentMethodsPage(driver) {
            @Override
            public int addressCount() {
                return 0;
            }

            @Override
            public boolean fill(String name, String testUser) {
                return false;
            }

            @Override
            public List<String> rowTexts() {
                return List.of();
            }

            @Override
            public void openFirstInvoice() {

            }
        };
        Assert.assertTrue(page.isOpen(), "User should be redirected to the Payment Methods page");
        Assert.assertFalse(page.showsErrorPage(), "No errors or broken page elements should appear");
    }

    @Test(description = "TFP-139: Verify that the user's invoices are displayed")
    public void TFP139_userInvoicesAreDisplayed() {
        new MyAccountPage(driver).openPage().openSection("Your Invoices");

        InvoicesPage page = new InvoicesPage(driver);
        page.waitUntilLoaded();

        Assert.assertTrue(page.invoiceCount() > 0, "Precondition: user has at least one invoice, and it should be listed");
        long distinct = page.invoiceNumberLinks().stream().map(e -> e.getText().trim()).distinct().count();
        Assert.assertEquals(distinct, (long) page.invoiceNumberLinks().size(), "No duplicate invoices should be displayed");
        Assert.assertFalse(page.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-218: Verify that the Your Orders page opens")
    public void TFP218_ordersPageOpens() {
        new MyAccountPage(driver).openPage().openSection("Your Orders");

        OrdersPage page = new OrdersPage(driver) {
            @Override
            public int addressCount() {
                return 0;
            }

            @Override
            public boolean fill(String name, String testUser) {
                return false;
            }

            @Override
            public void openFirstInvoice() {

            }
        };
        Assert.assertTrue(page.isOpen(), "Your Orders page should open");
        Assert.assertTrue(page.bodyText().toLowerCase().contains("order"), "Page content should identify the orders section");
        Assert.assertFalse(page.showsErrorPage(), "No errors or broken page elements should appear");
    }

    @Test(description = "TFP-232: Verify adding an address with empty required fields")
    public void TFP232_addAddressWithEmptyRequiredFields() {
        AddressesPage page = new AddressesPage(driver).openPage();
        page.clickAddAddress();
        page.submitForm();

        Assert.assertTrue(page.isFormStillDisplayed(), "User should remain on the address form");
        Assert.assertTrue(page.invalidFieldCount() > 0, "A validation message should show for empty required fields");
    }

    @Test(description = "TFP-241: Verify that the Subscribed Newsletters page opens")
    public void TFP241_subscribedNewslettersPageOpens() {
        new MyAccountPage(driver).openPage().openSection("Subscribed Newsletters");

        NewslettersPage page = new NewslettersPage(driver);
        Assert.assertTrue(page.isOpen(), "Subscribed Newsletters page should open");
        Assert.assertFalse(page.showsErrorPage(), "No errors should appear");
    }
}
