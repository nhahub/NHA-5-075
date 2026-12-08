package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardsPages;

import java.time.Duration;

public class DashboardsTest extends BaseTest {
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
    public void dsh01DashboardLoads(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.isDashboardDisplayed(), "The dashboard is not displayed");
    }

    @Test
    public void dsh02Breadcrumb(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.getBreadcrumbText().contains("Dashboards"), "The breadcrumb is incorrect");
    }

    @Test
    public void dsh03SidebarCount(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.getDashboardsCount() >= 5, "Dashboard count: " + page.getDashboardsCount());
    }

    @Test
    public void dsh04SidebarHasSales(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.getDashboardsText().contains("Sales"), "The Sales dashboard is missing");
    }

    @Test
    public void dsh05SidebarHasPipeline(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.getDashboardsText().contains("Pipeline"), "The Pipeline dashboard is missing");
    }

    @Test
    public void dsh06SidebarHasPos(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.getDashboardsText().contains("Point of Sale"), "The Point of Sale dashboard is missing");
    }

    @Test
    public void dsh07SwitchDashboard(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        page.clickDashboard(1);
        Assert.assertTrue(page.getCurrentUrl().contains("dashboard_id"), "The URL does not contain dashboard_id");
    }

    @Test
    public void dsh08SwitchKeepsSpreadsheet(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        page.clickDashboard(1);
        Assert.assertTrue(page.isDashboardDisplayed(), "The dashboard is not displayed after switching");
    }

    @Test
    public void dsh09PeriodButton(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.isPeriodButtonDisplayed(), "The period button is not displayed");
    }

    @Test
    public void dsh10ShareButton(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertTrue(page.isShareButtonDisplayed(), "The share button is not displayed");
    }

    @Test
    public void dsh11TitleCorrect(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        Assert.assertEquals(page.getPageTitle(), "Dashboards", "The browser tab title is incorrect");
    }

    @Test
    public void dsh12SwitchThirdDashboard(){
        driver.get(origin + "/odoo/dashboards");
        DashboardsPages page = new DashboardsPages(driver);
        page.clickDashboard(2);
        Assert.assertTrue(page.isDashboardDisplayed(), "The third dashboard is not displayed");
    }
}
