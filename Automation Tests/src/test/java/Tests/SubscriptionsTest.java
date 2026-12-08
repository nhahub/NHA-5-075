package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SubscriptionsPages;

import java.time.Duration;

public class SubscriptionsTest extends BaseTest {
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
    public void sub01ListLoads(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        Assert.assertTrue(page.isListDisplayed(), "The list is not displayed");
    }

    @Test
    public void sub02HeadersCorrect(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        String headers = page.getTableHeaders();
        Assert.assertTrue(headers.contains("Number"), "The Number column is missing");
        Assert.assertTrue(headers.contains("Customer"), "The Customer column is missing");
        Assert.assertTrue(headers.contains("Subscription Status"), "The Subscription Status column is missing");
    }

    @Test
    public void sub03RowsDisplayed(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        Assert.assertTrue(page.getRowsCount() > 0, "The list has no rows");
    }

    @Test
    public void sub04PagerFormat(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        String pager = page.getPagerText();
        Assert.assertTrue(pager.matches(".*\\d+-\\d+ / \\d+.*"), "Unexpected pagination text: " + pager);
    }

    @Test
    public void sub05SearchCustomer(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        String customer = page.getFirstRowCustomer();
        page.search(customer);
        Assert.assertTrue(page.getSearchFacetsCount() > 0, "The search did not apply a filter");
    }

    @Test
    public void sub06SearchKeepsRows(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        String customer = page.getFirstRowCustomer();
        page.search(customer);
        Assert.assertTrue(page.getRowsCount() > 0, "The search returned no results");
    }

    @Test
    public void sub07OpenForm(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openFirstSubscription();
        Assert.assertTrue(page.isFormDisplayed(), "The form did not open");
    }

    @Test
    public void sub08FormStatusBar(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openFirstSubscription();
        Assert.assertTrue(page.isStatusBarDisplayed(), "The status bar is not displayed");
    }

    @Test
    public void sub09FormPartner(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openFirstSubscription();
        Assert.assertTrue(page.isPartnerFieldDisplayed(), "The customer field is missing");
    }

    @Test
    public void sub10FormPlan(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openFirstSubscription();
        Assert.assertTrue(page.isPlanFieldDisplayed(), "The subscription plan field is missing");
    }

    @Test
    public void sub11FormNextInvoice(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openFirstSubscription();
        Assert.assertTrue(page.isNextInvoiceFieldDisplayed(), "The next invoice date is missing");
    }

    @Test
    public void sub12ConfigHasSettings(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openMenuSection("sale_subscription.menu_sale_subscription_config");
        Assert.assertTrue(page.getDropdownItemsText().contains("Settings"), "The Settings menu item is missing");
    }

    @Test
    public void sub13ConfigHasRecurringPlans(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openMenuSection("sale_subscription.menu_sale_subscription_config");
        Assert.assertTrue(page.getDropdownItemsText().contains("Recurring Plans"), "The Recurring Plans menu item is missing");
    }

    @Test
    public void sub14ReportingHasSubscriptions(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openMenuSection("sale_subscription.menu_sale_subscription_report");
        Assert.assertTrue(page.getDropdownItemsText().contains("Subscriptions"), "The Subscriptions menu item is missing");
    }

    @Test
    public void sub15ProductsHasPricelists(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        page.openMenuSection("sale_subscription.product_menu_catalog");
        Assert.assertTrue(page.getDropdownItemsText().contains("Pricelists"), "The Pricelists menu item is missing");
    }

    @Test
    public void sub16Breadcrumb(){
        driver.get(origin + "/odoo/subscriptions");
        SubscriptionsPages page = new SubscriptionsPages(driver);
        Assert.assertTrue(page.getBreadcrumbText().contains("Subscriptions"), "The breadcrumb is incorrect");
    }
}
