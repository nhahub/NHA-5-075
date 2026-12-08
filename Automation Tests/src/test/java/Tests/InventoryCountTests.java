package Tests;

import base.BarcodeBaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryCountTests extends BarcodeBaseTest {

    @Test(description = "TFP-571 Verify scanning a product in the inventory count adds it to the count")
    public void tfp571_scanProductAddsToCount() {
        scanner.openInventoryCount();
        scanner.scan(productBarcode);
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertEquals(scanner.lineCount(), 1, "Product was not added to the count");
        Assert.assertTrue(scanner.firstLineQty() >= 1, "Counted quantity is not shown");
    }

    @Test(description = "TFP-572 Verify scanning the same product again increases the counted quantity")
    public void tfp572_scanSameProductIncreasesQty() {
        scanner.openInventoryCount();
        String code = productBarcode;

        scanner.scan(code);
        Assert.assertEquals(scanner.lineCount(), 1, "Product was not added");
        double first = scanner.firstLineQty();

        scanner.scan(code);
        Assert.assertEquals(scanner.lineCount(), 1, "A duplicate line was created");
        double second = scanner.firstLineQty();

        Assert.assertEquals(second, first + 1, "Counted quantity did not increase by 1");
    }

    @Test(description = "TFP-574 Verify scanning an unknown barcode during the inventory count")
    public void tfp574_scanUnknownBarcodeInCount() {
        scanner.openInventoryCount();
        scanner.scan(productBarcode);
        int before = scanner.lineCount();
        double qtyBefore = scanner.firstLineQty();

        scanner.scan(unknownBarcode);
        Assert.assertTrue(scanner.waitForNotification(), "No message for unknown barcode");
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertEquals(scanner.lineCount(), before, "Existing count was affected");
        Assert.assertEquals(scanner.firstLineQty(), qtyBefore, "Existing quantity changed");
    }
}
