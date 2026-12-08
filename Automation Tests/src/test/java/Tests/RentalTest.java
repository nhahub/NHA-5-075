package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RentalPages;

import java.time.Duration;

public class RentalTest extends BaseTest {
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
    public void rnt01DashboardCards(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        String dashboard = page.getDashboardText();
        Assert.assertTrue(dashboard.contains("Today"), "The Today card is missing");
        Assert.assertTrue(dashboard.contains("Pickups"), "The Pickups card is missing");
        Assert.assertTrue(dashboard.contains("Returns"), "The Returns card is missing");
        Assert.assertTrue(dashboard.contains("Late"), "The Late card is missing");
    }

    @Test
    public void rnt02ListLoads(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        Assert.assertTrue(page.isListDisplayed(), "The list is not displayed");
    }

    @Test
    public void rnt03RowsDisplayed(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        Assert.assertTrue(page.getRowsCount() > 0, "The list has no rows");
    }

    @Test
    public void rnt04HeadersCorrect(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        String headers = page.getTableHeaders();
        Assert.assertTrue(headers.contains("Order Reference"), "The Order Reference column is missing");
        Assert.assertTrue(headers.contains("Customer"), "The Customer column is missing");
        Assert.assertTrue(headers.contains("Pick up Date"), "The Pick up Date column is missing");
    }

    @Test
    public void rnt05PagerFormat(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        String pager = page.getPagerText();
        Assert.assertTrue(pager.matches(".*\\d+-\\d+ / \\d+.*"), "Unexpected pagination text: " + pager);
    }

    @Test
    public void rnt06ScheduleGantt(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openMenuSection("sale_renting.menu_rental_schedule");
        page.waitForUrlContains("/odoo/rental-schedule");
        Assert.assertTrue(page.isGanttDisplayed(), "The Gantt view is not displayed");
    }

    @Test
    public void rnt07ScheduleUrl(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openMenuSection("sale_renting.menu_rental_schedule");
        page.waitForUrlContains("/odoo/rental-schedule");
        Assert.assertTrue(page.getCurrentUrl().contains("/odoo/rental-schedule"), "The URL is incorrect");
    }

    @Test
    public void rnt08OpenOrderForm(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openFirstRentalOrder();
        Assert.assertTrue(page.isFormDisplayed(), "The form did not open");
    }

    @Test
    public void rnt09FormBreadcrumb(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openFirstRentalOrder();
        Assert.assertTrue(page.getBreadcrumbText().contains("Rental Orders"), "The breadcrumb is incorrect");
    }

    @Test
    public void rnt10ConfigHasSettings(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openMenuSection("sale_renting.menu_rental_config");
        Assert.assertTrue(page.getDropdownItemsText().contains("Settings"), "The Settings menu item is missing");
    }

    @Test
    public void rnt11ConfigHasQuotationTemplates(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openMenuSection("sale_renting.menu_rental_config");
        Assert.assertTrue(page.getDropdownItemsText().contains("Quotation Templates"), "The Quotation Templates menu item is missing");
    }

    @Test
    public void rnt12ProductsHasPricelists(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openMenuSection("sale_renting.menu_catalog");
        Assert.assertTrue(page.getDropdownItemsText().contains("Pricelists"), "The Pricelists menu item is missing");
    }

    @Test
    public void rnt13ReportingOpens(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.openMenuSection("sale_renting.menu_rental_reporting");
        page.waitForUrlContains("/odoo/action-1312");
        Assert.assertTrue(page.getCurrentUrl().contains("/odoo/action-1312"), "The report page did not open");
    }

    @Test
    public void rnt14SearchCustomer(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.search("Acme");
        Assert.assertTrue(page.getSearchFacetsCount() > 0, "The search did not apply a filter");
    }

    @Test
    public void rnt15SearchKeepsList(){
        driver.get(origin + "/odoo/rental");
        RentalPages page = new RentalPages(driver);
        page.search("Acme");
        Assert.assertTrue(page.isListDisplayed(), "The list disappeared after searching");
    }
}
