package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.PosPages;

import java.time.Duration;

public class PosTest extends BaseTest {
    String origin;

    @BeforeMethod
    public void setup(){
        startBrowser();
        driver.manage().window().maximize();
        driver.get(DEMO_URL);
        new WebDriverWait(driver, Duration.ofSeconds(25))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".o_main_navbar")));
        origin = driver.getCurrentUrl().split("/odoo")[0];
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(){
        closeBrowser();
    }

    @Test
    public void pos01DashboardLoads(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        Assert.assertTrue(page.isDashboardDisplayed(), "The dashboard is not displayed");
    }

    @Test
    public void pos02Breadcrumb(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        Assert.assertTrue(page.getBreadcrumbText().contains("Point of Sale"), "The breadcrumb is incorrect");
    }

    @Test
    public void pos03ShopsCount(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        Assert.assertTrue(page.getShopsCount() > 0, "No shops are displayed");
    }

    @Test
    public void pos04OpenRegisterButtons(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        Assert.assertTrue(page.getOpenRegisterButtonsCount() >= 5, "Fewer than five Open Register buttons are displayed");
    }

    @Test
    public void pos05KioskButton(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        Assert.assertTrue(page.isKioskButtonDisplayed(), "The Start Kiosk button is not displayed");
    }

    @Test
    public void pos06OrdersSubmenu(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Orders");
        page.waitForUrlContains("/odoo/pos-orders");
        Assert.assertTrue(page.getCurrentUrl().contains("/odoo/pos-orders"), "The orders page did not open");
    }

    @Test
    public void pos07OrdersRows(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Orders");
        page.waitForUrlContains("/odoo/pos-orders");
        Assert.assertTrue(page.getRowsCount() > 0, "The orders list is empty");
    }

    @Test
    public void pos08OrdersHeaders(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Orders");
        page.waitForUrlContains("/odoo/pos-orders");
        String headers = page.getTableHeaders();
        Assert.assertTrue(headers.contains("Order Ref"), "The Order Ref column is missing");
        Assert.assertTrue(headers.contains("Total"), "The Total column is missing");
    }

    @Test
    public void pos09SessionsSubmenu(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Sessions");
        page.waitForUrlContains("/odoo/pos-sessions");
        Assert.assertTrue(page.getCurrentUrl().contains("/odoo/pos-sessions"), "The sessions page did not open");
    }

    @Test
    public void pos10SessionsRows(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Sessions");
        page.waitForUrlContains("/odoo/pos-sessions");
        Assert.assertTrue(page.getRowsCount() > 0, "The sessions list is empty");
    }

    @Test
    public void pos11SessionsHeaders(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Sessions");
        page.waitForUrlContains("/odoo/pos-sessions");
        String headers = page.getTableHeaders();
        Assert.assertTrue(headers.contains("Session ID"), "The Session ID column is missing");
        Assert.assertTrue(headers.contains("Status"), "The Status column is missing");
    }

    @Test
    public void pos12PaymentsOpens(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_of_sale");
        page.clickDropdownItem("Payments");
        page.waitForUrlContains("/odoo/action-964");
        Assert.assertTrue(page.getBreadcrumbText().contains("Payments"), "The payments page did not open");
    }

    @Test
    public void pos13ProductsHasPricelists(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.pos_config_menu_catalog");
        Assert.assertTrue(page.getDropdownItemsText().contains("Pricelists"), "The Pricelists menu item is missing");
    }

    @Test
    public void pos14ConfigHasPaymentMethods(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_config_product");
        Assert.assertTrue(page.getDropdownItemsText().contains("Payment Methods"), "The Payment Methods menu item is missing");
    }

    @Test
    public void pos15ReportingHasSessionReport(){
        driver.get(origin + "/odoo/point-of-sale");
        PosPages page = new PosPages(driver);
        page.openMenuSection("point_of_sale.menu_point_rep");
        Assert.assertTrue(page.getDropdownItemsText().contains("Session Report"), "The Session Report menu item is missing");
    }
}
