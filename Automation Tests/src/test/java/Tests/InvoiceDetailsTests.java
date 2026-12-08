package Tests;

import com.tfp.pages.InvoicesPage;
import com.tfp.pages.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.regex.Pattern;

public class InvoiceDetailsTests extends PortalBaseTest {

    static final Pattern DATE = Pattern.compile("\\d{1,4}[/.-]\\d{1,2}[/.-]\\d{1,4}");
    static final Pattern AMOUNT = Pattern.compile("\\d+([.,]\\d{2})");

    private InvoicesPage openInvoices() {
        new MyAccountPage(driver).openPage().openSection("Your Invoices");
        InvoicesPage page = new InvoicesPage(driver);
        page.waitUntilLoaded();
        Assert.assertTrue(page.invoiceCount() > 0, "Precondition: the user needs at least one invoice");
        return page;
    }

    @Test(description = "TFP-140: Verify invoice numbers")
    public void TFP140_invoiceNumbers() {
        InvoicesPage page = openInvoices();
        List<String> numbers = page.invoiceNumberLinks().stream().map(e -> e.getText().trim()).toList();

        Assert.assertEquals(numbers.size(), page.invoiceCount(), "Every invoice should have a number");
        Assert.assertTrue(numbers.stream().noneMatch(String::isBlank), "No invoice number should be blank");
        Assert.assertEquals(numbers.stream().distinct().count(), (long) numbers.size(), "No duplicate invoice numbers");
    }

    @Test(description = "TFP-141: Verify invoice dates")
    public void TFP141_invoiceDates() {
        for (String row : openInvoices().rowTexts()) {
            Assert.assertTrue(DATE.matcher(row).find(), "Invoice row should show a date: " + row);
        }
    }

    @Test(description = "TFP-142: Verify invoice amounts")
    public void TFP142_invoiceAmounts() {
        for (String row : openInvoices().rowTexts()) {
            Assert.assertTrue(AMOUNT.matcher(row).find(), "Invoice row should show an amount: " + row);
        }
    }

    @Test(description = "TFP-143: Verify invoice payment status")
    public void TFP143_invoicePaymentStatus() {
        for (String row : openInvoices().rowTexts()) {
            String r = row.toLowerCase();
            Assert.assertTrue(r.contains("paid") || r.contains("partial") || r.contains("reversed")
                    || r.contains("draft") || r.contains("cancel"), "Invoice row should show a status: " + row);
        }
    }

    @Test(description = "TFP-144: Verify that the user can open an invoice")
    public void TFP144_openInvoice() {
        InvoicesPage page = openInvoices();
        String list = page.currentUrl();
        page.openFirstInvoice();

        Assert.assertTrue(page.waitForUrlChange(list), "The invoice should open");
        Assert.assertTrue(page.currentUrl().contains("/my/invoices/"), "The invoice details page should be displayed");
        Assert.assertFalse(page.showsErrorPage(), "No error page should appear");
    }
}
