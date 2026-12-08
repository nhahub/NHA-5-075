package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class AccountingDashboardTests extends EmployeeBaseTest {

    private static final String APP = "Accounting";

    private void assertCardButtonNavigates(String card, String button, String... expectedText) {
        backend.openApp(APP);
        String before = backend.currentUrl();
        backend.clickInCard(card, button);

        Assert.assertTrue(backend.waitForUrlChange(before), card + " > " + button + " should navigate");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
        for (String text : expectedText) {
            Assert.assertTrue(backend.bodyContains(text), "Page should mention: " + text);
        }
    }

    @Test(description = "TFP-317: Verify that the Accounting Dashboard loads successfully")
    public void TFP317_dashboardLoads() {
        backend.openApp(APP);

        Assert.assertFalse(backend.showsErrorPage(), "Dashboard should load without errors");
        Assert.assertTrue(backend.kanbanCardCount() > 0, "At least one dashboard section should be displayed");
    }

    @Test(description = "TFP-318: Verify that all dashboard cards are displayed")
    public void TFP318_allDashboardCardsDisplayed() {
        backend.openApp(APP);
        backend.scrollActionAreaToBottom();

        List<String> missing = new ArrayList<>();
        for (String card : new String[]{"Invoices", "Expenses", "Cash", "Receivable", "Payable", "Sales",
                "Purchases", "Bank", "Point of Sale Closing", "Point of Sale", "Tax Returns", "Salaries"}) {
            if (!backend.bodyContains(card)) missing.add(card);
        }
        Assert.assertTrue(missing.isEmpty(), "Missing dashboard sections: " + missing);
    }

    @Test(description = "TFP-320: Verify dashboard scrolling functionality")
    public void TFP320_dashboardScrolling() {
        backend.openApp(APP);
        backend.scrollActionAreaToBottom();
        long bottom = backend.actionAreaScrollTop();
        js("var e=document.querySelector('.o_content')||document.scrollingElement;e.scrollTop=0;");

        Assert.assertTrue(bottom > 0, "Dashboard should scroll down");
        Assert.assertEquals(backend.actionAreaScrollTop(), 0L, "Dashboard should scroll back to the top");
    }

    @Test(description = "TFP-326: Verify navigation through the Sales New button")
    public void TFP326_salesNewButton() {
        assertCardButtonNavigates("Sales", "New");
        Assert.assertTrue(backend.isFormOpen(), "A new sales document form should open");
    }

    @Test(description = "TFP-327: Verify Sales To Validate navigation")
    public void TFP327_salesToValidate() {
        assertCardButtonNavigates("Sales", "To Validate");
    }

    @Test(description = "TFP-328: Verify Sales Unpaid navigation")
    public void TFP328_salesUnpaid() {
        assertCardButtonNavigates("Sales", "Unpaid", "Unpaid");
    }

    @Test(description = "TFP-329: Verify Sales Late navigation")
    public void TFP329_salesLate() {
        assertCardButtonNavigates("Sales", "Late", "Late");
    }

    @Test(description = "TFP-331: Verify Purchases New functionality")
    public void TFP331_purchasesNew() {
        assertCardButtonNavigates("Purchases", "New");
        Assert.assertTrue(backend.isFormOpen(), "A new purchase document form should open");
    }

    @Test(description = "TFP-332: Verify Purchases To Validate and To Pay navigation")
    public void TFP332_purchasesToValidateAndToPay() {
        assertCardButtonNavigates("Purchases", "To Validate");
        backend.openApp(APP);
        String before = backend.currentUrl();
        backend.clickInCard("Purchases", "To Pay");
        Assert.assertTrue(backend.waitForUrlChange(before), "Purchases > To Pay should navigate");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-333: Verify Bank Transactions navigation")
    public void TFP333_bankTransactions() {
        assertCardButtonNavigates("Bank", "Transactions");
    }

    @Test(description = "TFP-335: Verify Cash Transactions navigation")
    public void TFP335_cashTransactions() {
        assertCardButtonNavigates("Cash", "Transactions");
    }

    @Test(description = "TFP-336: Verify Point of Sale Closing New functionality")
    public void TFP336_posClosingNew() {
        assertCardButtonNavigates("Point of Sale Closing", "New");
    }

    @Test(description = "TFP-337: Verify Point of Sale New functionality")
    public void TFP337_posNew() {
        assertCardButtonNavigates("Point of Sale", "New");
    }

    @Test(description = "TFP-351: Verify Set Company Data navigation")
    public void TFP351_setCompanyDataNavigation() {
        backend.openApp(APP);
        String before = backend.currentUrl();
        backend.clickText("Set Company Data");

        Assert.assertTrue(backend.waitForUrlChange(before), "Set Company Data should navigate");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-352: Verify Activate E-Invoicing navigation")
    public void TFP352_activateEInvoicingNavigation() {
        backend.openApp(APP);
        String before = backend.currentUrl();
        backend.clickText("Activate E-Invoicing");

        Assert.assertTrue(backend.waitForUrlChange(before), "Activate E-Invoicing should navigate");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-353: Verify Tax Returns navigation")
    public void TFP353_taxReturnsNavigation() {
        assertCardButtonNavigates("Tax Returns", "Tax");
    }

    @Test(description = "TFP-360: Verify dashboard search functionality")
    public void TFP360_dashboardSearch() {
        backend.openApp(APP);
        backend.search("Bank");

        Assert.assertTrue(backend.hasSearchFacet(), "The search term should be applied as a filter");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    @Test(description = "TFP-364: Verify dashboard after refreshing the browser")
    public void TFP364_dashboardAfterRefresh() {
        backend.openApp(APP);
        int before = backend.kanbanCardCount();
        backend.refresh();

        Assert.assertTrue(before > 0, "Dashboard should show cards before refreshing");
        Assert.assertEquals(backend.kanbanCardCount(), before, "Same sections should show after refreshing");
        Assert.assertFalse(backend.showsErrorPage(), "No error page should appear");
    }

    private void js(String script) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script);
    }
}
