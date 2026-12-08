package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SalesPages;

import java.time.Duration;

public class SalesTest extends BaseTest {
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
    public void sls01ListLoads(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        Assert.assertTrue(page.isListDisplayed(), "The list is not displayed");
    }

    @Test
    public void sls02HeadersCorrect(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        String headers = page.getTableHeaders();
        Assert.assertTrue(headers.contains("Number"), "The Number column is missing");
        Assert.assertTrue(headers.contains("Customer"), "The Customer column is missing");
        Assert.assertTrue(headers.contains("Total"), "The Total column is missing");
    }

    @Test
    public void sls03RowsDisplayed(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        Assert.assertTrue(page.getRowsCount() > 0, "The list has no rows");
    }

    @Test
    public void sls04PagerFormat(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        String pager = page.getPagerText();
        Assert.assertTrue(pager.matches(".*\\d+-\\d+ / \\d+.*"), "Unexpected pagination text: " + pager);
    }

    @Test
    public void sls05SearchCustomerFacet(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        String customer = page.getFirstRowCustomer();
        page.search(customer);
        Assert.assertTrue(page.getSearchFacetsCount() > 0, "The search did not apply a filter");
    }

    @Test
    public void sls06SearchKeepsRows(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        String customer = page.getFirstRowCustomer();
        page.search(customer);
        Assert.assertTrue(page.getRowsCount() > 0, "The search returned no results");
    }

    @Test
    public void sls07SearchByNumber(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        String number = page.getFirstRowNumber();
        page.search(number);
        Assert.assertTrue(page.getSearchFacetsCount() > 0, "Searching by number did not apply a filter");
    }

    @Test
    public void sls08NewButtonDropdown(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.clickNewButton();
        Assert.assertTrue(page.isDropdownDisplayed(), "The dropdown menu did not open");
    }

    @Test
    public void sls09DropdownHasNewQuotation(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.clickNewButton();
        Assert.assertTrue(page.getDropdownItemsText().contains("New Quotation"), "The New Quotation menu item is missing");
    }

    @Test
    public void sls10NewQuotationFormOpens(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.clickNewButton();
        page.clickDropdownItem("New Quotation");
        Assert.assertTrue(page.isFormDisplayed(), "The form did not open");
    }

    @Test
    public void sls11FormHasPartner(){
        driver.get(origin + "/odoo/sales/new");
        SalesPages page = new SalesPages(driver);
        Assert.assertTrue(page.isPartnerFieldDisplayed(), "The customer field is missing");
    }

    @Test
    public void sls12FormHasOrderLines(){
        driver.get(origin + "/odoo/sales/new");
        SalesPages page = new SalesPages(driver);
        Assert.assertTrue(page.isOrderLineDisplayed(), "The order lines are missing");
    }

    @Test
    public void sls13FormHasValidityDate(){
        driver.get(origin + "/odoo/sales/new");
        SalesPages page = new SalesPages(driver);
        Assert.assertTrue(page.isValidityDateDisplayed(), "The validity date is missing");
    }

    @Test
    public void sls14CreateQuotationSaves(){
        driver.get(origin + "/odoo/sales/new");
        SalesPages page = new SalesPages(driver);
        page.fillCustomer("Acme");
        page.pickFirstAutocomplete();
        page.clickSave();
        page.waitForBreadcrumb("S0");
        Assert.assertTrue(page.getBreadcrumbText().contains("S0"), "The quotation was not saved");
    }

    @Test
    public void sls15OpenQuotationForm(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.openFirstQuotation();
        Assert.assertTrue(page.isFormDisplayed(), "The form did not open");
    }

    @Test
    public void sls16FormHasStatusBar(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.openFirstQuotation();
        Assert.assertTrue(page.isStatusBarDisplayed(), "The status bar is not displayed");
    }

    @Test
    public void sls17SwitchToKanban(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.switchToKanbanView();
        Assert.assertTrue(page.getKanbanCardsCount() > 0, "The Kanban view has no cards");
    }

    @Test
    public void sls18SwitchToCalendar(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.switchToCalendarView();
        Assert.assertTrue(page.getCurrentUrl().contains("/odoo/sales"), "The calendar did not open");
    }

    @Test
    public void sls19OrdersSubmenu(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.openMenuSection("sale.sale_order_menu");
        page.clickDropdownItem("Orders");
        page.waitForBreadcrumb("Orders");
        Assert.assertTrue(page.isListDisplayed(), "The orders list is not displayed");
    }

    @Test
    public void sls20CustomersSubmenu(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.openMenuSection("sale.sale_order_menu");
        page.clickDropdownItem("Customers");
        page.waitForUrlContains("/odoo/customers");
        Assert.assertTrue(page.getRowsCount() > 0, "The customers list is empty");
    }

    @Test
    public void sls21ProductsMenuHasPricelists(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.openMenuSection("sale.product_menu_catalog");
        Assert.assertTrue(page.getDropdownItemsText().contains("Pricelists"), "The Pricelists menu item is missing");
    }

    @Test
    public void sls22ConfigurationMenuHasSettings(){
        driver.get(origin + "/odoo/sales");
        SalesPages page = new SalesPages(driver);
        page.openMenuSection("sale.menu_sale_config");
        Assert.assertTrue(page.getDropdownItemsText().contains("Settings"), "The Settings menu item is missing");
    }
}
