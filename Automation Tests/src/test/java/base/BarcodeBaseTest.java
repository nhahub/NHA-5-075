package base;

import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.BarcodeScannerPage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public abstract class BarcodeBaseTest extends BaseTest {
    protected BarcodeScannerPage scanner;

    protected final String productBarcode = "06016478556332";
    protected final String packagingBarcode = "CHANGE_ME_PACKAGING_BARCODE";
    protected final String trackingNumber = "CHANGE_ME_LOT_OR_SERIAL";
    protected final String pickingBarcode = "CHANGE_ME_PICKING_REFERENCE";
    protected final String contactWithTransfersBarcode = "CHANGE_ME_CONTACT_BARCODE";
    protected final String contactWithoutTransfersBarcode = "CHANGE_ME_CONTACT_BARCODE_2";
    protected final String operationTypeBarcode = "WHIN";
    protected final String unknownBarcode = "000000000000UNKNOWN";
    protected final String[] demoSheetBarcodes = {
            "10133785575281", "10133785575282", "10133785575283"
    };

    @BeforeClass(alwaysRun = true)
    public void setUpBarcodeBrowser() {
        startBrowser("--window-size=1366,900", "--disable-notifications",
                "--no-first-run", "--no-default-browser-check",
                "--disable-search-engine-choice-screen", "--disable-popup-blocking");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        sleep(3000);
        keepSingleTab();

        scanner = new BarcodeScannerPage(driver);
        scanner.login();
        scanner.openHome();
    }

    @BeforeMethod
    public void restoreBarcodeHome() {
        dismissAlert();
        keepSingleTab();
        scanner.openHome();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownBarcodeBrowser() {
        scanner = null;
        closeBrowser();
    }

    protected String required(String value) {
        if (value.startsWith("CHANGE_ME")) {
            throw new SkipException("Test data is not set: " + value);
        }
        return value;
    }

    private void dismissAlert() {
        try {
            driver.switchTo().alert().dismiss();
        } catch (Exception ignored) {
        }
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    private void keepSingleTab() {
        try {
            List<String> handles = new ArrayList<>(driver.getWindowHandles());
            if (handles.size() <= 1) {
                return;
            }

            String keep = null;
            for (String handle : handles) {
                driver.switchTo().window(handle);
                String url = driver.getCurrentUrl();
                if (!url.startsWith("chrome://") && !url.startsWith("edge://")) {
                    keep = handle;
                    break;
                }
            }
            if (keep == null) {
                keep = handles.get(0);
            }

            for (String handle : handles) {
                if (!handle.equals(keep)) {
                    driver.switchTo().window(handle);
                    driver.close();
                }
            }
            driver.switchTo().window(keep);
        } catch (Exception ignored) {
        }
    }
}
