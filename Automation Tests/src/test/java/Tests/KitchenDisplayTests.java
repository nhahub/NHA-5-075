package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class KitchenDisplayTests extends EmployeeBaseTest {

    private static final String APP = "Kitchen Display";

    @Test(description = "TFP-276: Verify that Kitchen Display opens successfully")
    public void TFP276_kitchenDisplayOpens() {
        String home = backend.openHome().currentUrl();
        backend.openApp(APP);

        Assert.assertTrue(backend.waitForUrlChange(home), "Kitchen Display should open");
        Assert.assertFalse(backend.showsErrorPage(), "Kitchen Display should open without errors");
        Assert.assertFalse(backend.bodyText().isBlank(), "Kitchen screen layout should be displayed");
    }

    @Test(description = "TFP-278: Verify Preparation Screen navigation")
    public void TFP278_preparationScreenNavigation() {
        backend.openApp(APP);
        String before = backend.currentUrl();
        backend.clickText("Preparation Screen");

        Assert.assertTrue(backend.waitForUrlChange(before), "Preparation Screen should open");
        Assert.assertFalse(backend.showsErrorPage(), "Preparation Screen should open without errors");
    }

    @Test(description = "TFP-279: Verify Order Status Screen navigation")
    public void TFP279_orderStatusScreenNavigation() {
        backend.openApp(APP);
        String before = backend.currentUrl();
        backend.clickText("Order Status Screen");

        Assert.assertTrue(backend.waitForUrlChange(before), "Order Status Screen should open");
        Assert.assertFalse(backend.showsErrorPage(), "Order Status Screen should open without errors");
    }

    @Test(description = "TFP-280: Verify New button functionality")
    public void TFP280_newButtonOpensEmptyForm() {
        backend.openApp(APP);
        backend.clickText("New");

        Assert.assertTrue(backend.isFormOpen(), "A new empty form should open");
        Assert.assertFalse(backend.showsErrorPage(), "The form should open without errors");
    }
}
