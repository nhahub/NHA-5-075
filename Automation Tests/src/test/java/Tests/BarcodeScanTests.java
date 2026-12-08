package Tests;

import base.BarcodeBaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BarcodeScanTests extends BarcodeBaseTest {

    @Test(description = "TFP-553 Verify scanning a product barcode locates the product")
    public void tfp553_scanProductBarcode() {
        scanner.scan(productBarcode);
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isClientActionDisplayed() || scanner.lineCount() > 0,
                "Product was not located/displayed after scan");
    }

    @Test(description = "TFP-554 Verify scanning a packaging barcode locates the product")
    public void tfp554_scanPackagingBarcode() {
        scanner.scan(required(packagingBarcode));
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isClientActionDisplayed() || scanner.lineCount() > 0,
                "Product of the packaging was not located");
    }

    @Test(description = "TFP-555 Verify scanning a tracking number finds the related transfer")
    public void tfp555_scanTrackingNumber() {
        scanner.scan(required(trackingNumber));
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isClientActionDisplayed(), "Related transfer was not opened/listed");
    }

    @Test(description = "TFP-556 Verify scanning a picking barcode opens the picking")
    public void tfp556_scanPicking() {
        String picking = required(pickingBarcode);
        scanner.scan(picking);
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isClientActionDisplayed(), "Picking screen did not open");
        Assert.assertTrue(scanner.pageContains(picking) || scanner.lineCount() > 0,
                "Picking opened but shows no reference/products");
    }

    @Test(description = "TFP-557 Verify scanning a contact barcode shows their pending transfers")
    public void tfp557_scanContactWithTransfers() {
        scanner.scan(required(contactWithTransfersBarcode));
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isClientActionDisplayed() || scanner.lineCount() > 0,
                "Pending transfers of the contact are not displayed");
    }

    @Test(description = "TFP-558 Verify scanning a contact that has no pending transfers")
    public void tfp558_scanContactWithoutTransfers() {
        scanner.scan(required(contactWithoutTransfersBarcode));
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");

        boolean messageShown = scanner.waitForNotification();
        Assert.assertTrue(messageShown || scanner.lineCount() == 0,
                "Expected a clear message or an empty list");
    }

    @Test(description = "TFP-559 Verify scanning an operation type barcode starts the operation")
    public void tfp559_scanOperationType() {
        scanner.scan(operationTypeBarcode);
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isClientActionDisplayed(), "Operation screen did not open");
    }

    @Test(description = "TFP-560 Verify scanning an unknown barcode")
    public void tfp560_scanUnknownBarcode() {
        scanner.scan(unknownBarcode);
        Assert.assertTrue(scanner.waitForNotification(), "No message shown for unknown barcode");
        Assert.assertFalse(scanner.notificationText().isBlank(), "Message is empty");
        Assert.assertFalse(scanner.hasErrorDialog(), "Error/crash dialog appeared");

        scanner.scan(unknownBarcode);
        Assert.assertFalse(scanner.hasErrorDialog(), "Scanner broke on the second scan");
    }

    @Test(description = "TFP-561 Verify scanning an empty barcode")
    public void tfp561_scanEmptyBarcode() {
        scanner.scan("");
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
        Assert.assertTrue(scanner.isHomeDisplayed(), "No action expected, but the screen changed");
    }

    @Test(description = "TFP-562 Verify scanning the same barcode twice in a row")
    public void tfp562_scanSameBarcodeTwice() {
        String code = productBarcode;
        scanner.scan(code);
        boolean firstOk = !scanner.hasErrorDialog();
        scanner.scan(code);
        Assert.assertTrue(firstOk && !scanner.hasErrorDialog(), "Error on repeated scan");
        Assert.assertTrue(scanner.lineCount() <= 1 || scanner.isClientActionDisplayed(),
                "Duplicated results after scanning twice");
    }

    @Test(description = "TFP-563 Verify scanning the barcodes of the demo data sheet")
    public void tfp563_scanDemoSheetBarcodes() {
        for (String code : demoSheetBarcodes) {
            scanner.openHome();
            scanner.scan(code);
            Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog for barcode " + code);
            Assert.assertTrue(scanner.isClientActionDisplayed() || scanner.lineCount() > 0,
                    "Barcode not recognized: " + code);
        }
    }

    @Test(description = "TFP-564 Verify tapping the 'Scan or tap' illustration")
    public void tfp564_tapIllustration() {
        scanner.clickIllustration();
        Assert.assertFalse(scanner.hasErrorDialog(), "Error dialog appeared");
    }
}
