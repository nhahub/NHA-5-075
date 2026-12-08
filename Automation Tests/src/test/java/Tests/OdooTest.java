package Tests;

import base.BarcodeBaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.OdooPage;

import java.util.List;

public class OdooTest extends BarcodeBaseTest {

    OdooPage odoo;

    @BeforeMethod
    public void setUp() {
        odoo = new OdooPage(driver);
        odoo.openSite();
    }

    @AfterMethod(alwaysRun = true)
    public void restoreWindow() {
        if (driver != null) {
            driver.manage().window().setSize(new Dimension(1366, 900));
        }
    }

    @Test
    public void test538() {
        odoo.openBarcode();
        Assert.assertFalse(odoo.hasError());
        Assert.assertTrue(driver.getPageSource().contains("Barcode Scanner"));
        Assert.assertTrue(odoo.button("Operations").isDisplayed());
        Assert.assertTrue(odoo.button("Count Inventory").isDisplayed());
    }

    @Test
    public void test539() {
        odoo.openBarcode();
        Assert.assertTrue(driver.getPageSource().contains("Scan or tap"));
    }

    @Test
    public void test540() {
        odoo.openBarcode();
        String text = driver.findElement(By.tagName("body")).getText().toLowerCase();
        Assert.assertTrue(text.contains("product"));
        Assert.assertTrue(text.contains("tracking number"));
        Assert.assertTrue(text.contains("picking"));
        Assert.assertTrue(text.contains("contact"));
        Assert.assertTrue(text.contains("operation type"));
    }

    @Test
    public void test541() {
        odoo.openBarcode();
        WebElement ops = odoo.button("Operations");
        WebElement count = odoo.button("Count Inventory");
        Assert.assertTrue(ops.isDisplayed() && ops.isEnabled());
        Assert.assertTrue(count.isDisplayed() && count.isEnabled());
    }

    @Test
    public void test542() {
        odoo.openBarcode();
        driver.navigate().refresh();
        odoo.sleep(3000);
        Assert.assertFalse(odoo.hasError());
        Assert.assertTrue(driver.getPageSource().contains("Scan or tap"));
        Assert.assertTrue(odoo.button("Operations").isDisplayed());
        Assert.assertTrue(odoo.button("Count Inventory").isDisplayed());
    }

    @Test
    public void test543() {
        odoo.openBarcode();
        driver.manage().window().setSize(new Dimension(400, 800));
        odoo.sleep(2000);
        Assert.assertTrue(odoo.button("Operations").isDisplayed());
        Assert.assertTrue(odoo.button("Count Inventory").isDisplayed());
        JavascriptExecutor js = (JavascriptExecutor) driver;
        long width = (Long) js.executeScript("return document.documentElement.scrollWidth");
        long inner = (Long) js.executeScript("return window.innerWidth");
        Assert.assertTrue(width <= inner);
    }

    @Test
    public void test544() {
        odoo.openBarcode();
        odoo.button("Operations").click();
        odoo.sleep(2000);
        driver.navigate().back();
        odoo.sleep(2000);
        Assert.assertFalse(odoo.hasError());
        Assert.assertTrue(odoo.button("Count Inventory").isDisplayed());
    }

    @Test
    public void test545() {
        odoo.openBarcode();
        Assert.assertTrue(driver.getPageSource().contains("Barcode Scanner"));
        Assert.assertTrue(driver.findElements(By.cssSelector("header, .o_navbar")).size() > 0);
    }

    @Test
    public void test546() {
        odoo.openBarcode();
        List<WebElement> b = odoo.banner();
        Assert.assertTrue(b.size() > 0);
        Assert.assertTrue(b.get(0).getText().contains("Print the demo data sheet to test, or barcodes for operations."));
        Assert.assertTrue(b.get(0).findElements(By.tagName("a")).size() >= 2);
    }

    @Test
    public void test547() {
        odoo.openBarcode();
        driver.findElement(By.linkText("demo data sheet")).click();
        odoo.sleep(3000);
        Assert.assertFalse(odoo.hasError());
    }

    @Test
    public void test548() {
        odoo.openBarcode();
        driver.findElement(By.linkText("barcodes")).click();
        odoo.sleep(3000);
        Assert.assertFalse(odoo.hasError());
    }

    @Test
    public void test549() {
        odoo.openBarcode();
        odoo.banner().get(0).findElement(By.cssSelector(".btn-close")).click();
        WebElement remove = odoo.removeButton();
        remove.click();
        odoo.sleep(2000);
        Assert.assertEquals(odoo.banner().size(), 0);
        Assert.assertTrue(odoo.button("Operations").isDisplayed());
        Assert.assertTrue(odoo.button("Count Inventory").isDisplayed());
    }

    @Test
    public void test550() {
        odoo.openBarcode();
        odoo.banner().get(0).findElement(By.cssSelector(".btn-close")).click();
        WebElement remove = odoo.removeButton();
        remove.click();
        odoo.sleep(2000);
        driver.navigate().refresh();
        odoo.sleep(3000);
        Assert.assertFalse(odoo.hasError());
        System.out.println("banner displayed again: " + (odoo.banner().size() > 0));
    }

    @Test
    public void test552() {
        odoo.openBarcode();
        WebElement icon = driver.findElement(By.cssSelector(".fa-download, [title*='nstall']"));
        icon.click();
        odoo.sleep(2000);
        Assert.assertFalse(odoo.hasError());
    }

    @Test
    public void test565() {
        odoo.openBarcode();
        odoo.button("Operations").click();
        odoo.sleep(2000);
        Assert.assertFalse(odoo.hasError());
    }

    @Test
    public void test570() {
        odoo.openBarcode();
        odoo.button("Count Inventory").click();
        odoo.sleep(2000);
        Assert.assertFalse(odoo.hasError());
    }
}
