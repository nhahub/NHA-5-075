package Tests;

import com.tfp.pages.MyAccountPage;
import com.tfp.pages.OrdersPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.regex.Pattern;

public class OrderTests extends PortalBaseTest {

    private static final Pattern DATE = Pattern.compile("\\d{1,4}[/.-]\\d{1,2}[/.-]\\d{1,4}");
    private static final Pattern AMOUNT = Pattern.compile("\\d+([.,]\\d{2})");

    private OrdersPage openOrders() {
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
        page.waitUntilLoaded();
        Assert.assertTrue(page.rowTexts().size() > 0, "Precondition: the user needs at least one order");
        return page;
    }

    @Test(description = "TFP-219: Verify that the user's orders are displayed")
    public void TFP219_ordersAreDisplayed() {
        OrdersPage page = openOrders();

        Assert.assertTrue(page.rowTexts().size() > 0, "Orders should be listed");
        Assert.assertFalse(page.showsErrorPage(), "The list should display without errors");
    }

    @Test(description = "TFP-220: Verify order numbers")
    public void TFP220_orderNumbers() {
        OrdersPage page = openOrders();
        List<String> numbers = page.numberLinks().stream().map(WebElement::getText).map(String::trim).toList();

        Assert.assertEquals(numbers.size(), page.rowTexts().size(), "Every order should show a number");
        Assert.assertTrue(numbers.stream().noneMatch(String::isBlank), "No order number should be blank");
        Assert.assertEquals(numbers.stream().distinct().count(), (long) numbers.size(), "Order numbers should be unique");
    }

    @Test(description = "TFP-221: Verify order dates")
    public void TFP221_orderDates() {
        for (String row : openOrders().rowTexts()) {
            Assert.assertTrue(DATE.matcher(row).find(), "Order row should show a date: " + row);
        }
    }

    @Test(description = "TFP-222: Verify order totals")
    public void TFP222_orderTotals() {
        for (String row : openOrders().rowTexts()) {
            Assert.assertTrue(AMOUNT.matcher(row).find(), "Order row should show a total: " + row);
        }
    }

    @Test(description = "TFP-223: Verify order status")
    public void TFP223_orderStatus() {
        for (String row : openOrders().rowTexts()) {
            String[] lines = row.split("\\R");
            Assert.assertTrue(lines.length > 1 && !lines[lines.length - 1].isBlank(),
                    "Order row should end with a status: " + row);
        }
    }

    @Test(description = "TFP-224: Verify that the user can open an order")
    public void TFP224_openOrder() {
        OrdersPage page = openOrders();
        String list = page.currentUrl();
        page.openFirstOrder();

        Assert.assertTrue(page.waitForUrlChange(list), "The order should open");
        Assert.assertTrue(page.currentUrl().contains("/my/orders/"), "The order details page should be displayed");
        Assert.assertFalse(page.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-227: Verify that order details remain correct after refreshing")
    public void TFP227_orderDetailsAfterRefresh() {
        OrdersPage page = openOrders();
        page.openFirstOrder();
        page.waitForUrlContains("/my/orders/");
        String before = page.contentText();
        driver.navigate().refresh();

        Assert.assertEquals(page.contentText(), before, "Order details should be the same after refreshing");
        Assert.assertFalse(page.showsErrorPage(), "No error or blank page should appear");
    }
}
