package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CrmPages;

import java.time.Duration;

public class CrmTest extends BaseTest {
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
    public void crm01PipelineOpens(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        Assert.assertTrue(page.isPipelineDisplayed(), "The Pipeline view is not displayed");
        Assert.assertEquals(page.getPageTitle(), "Pipeline", "The page title is incorrect");
    }

    @Test
    public void crm02KanbanColumnsShown(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        String pipeline = page.getPipelineText();
        Assert.assertTrue(pipeline.contains("New"), "The New column is missing");
        Assert.assertTrue(pipeline.contains("Qualified"), "The Qualified column is missing");
        Assert.assertTrue(pipeline.contains("Proposition"), "The Proposition column is missing");
        Assert.assertTrue(pipeline.contains("Won"), "The Won column is missing");
    }

    @Test
    public void crm03CardsAreDisplayed(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        Assert.assertTrue(page.getCardsCount() > 0, "No opportunities are displayed");
    }

    @Test
    public void crm04SearchAddsFacet(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.search("Acme");
        Assert.assertTrue(page.getSearchFacetsCount() > 0, "The search did not apply a filter");
    }

    @Test
    public void crm05SearchKeepsResults(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.search("Acme");
        Assert.assertTrue(page.isPipelineDisplayed(), "The page disappeared after searching");
    }

    @Test
    public void crm06CreateLeadFromKanban(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        String leadName = "Auto Lead " + System.currentTimeMillis();
        page.createLead(leadName);
        Assert.assertTrue(page.isLeadDisplayed(leadName), "The new opportunity is not displayed");
    }

    @Test
    public void crm07OpenCardShowsForm(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        Assert.assertTrue(page.isFormDisplayed(), "The form did not open");
    }

    @Test
    public void crm08FormHasNameField(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        Assert.assertTrue(page.isNameFieldDisplayed(), "The name field is missing");
    }

    @Test
    public void crm09FormHasPartnerField(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        Assert.assertTrue(page.isPartnerFieldDisplayed(), "The customer field is missing");
    }

    @Test
    public void crm10FormHasEmailField(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        Assert.assertTrue(page.isEmailFieldDisplayed(), "The email field is missing");
    }

    @Test
    public void crm11FormHasPhoneField(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        Assert.assertTrue(page.isPhoneFieldDisplayed(), "The phone field is missing");
    }

    @Test
    public void crm12FormHasRevenueField(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        Assert.assertTrue(page.isRevenueFieldDisplayed(), "The revenue field is missing");
    }

    @Test
    public void crm13EditLeadAndSave(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        String newName = "Edited Lead " + System.currentTimeMillis();
        page.changeLeadName(newName);
        page.clickSave();
        page.waitForBreadcrumb(newName);
        Assert.assertTrue(page.getBreadcrumbText().contains(newName), "The name was not saved");
    }

    @Test
    public void crm14BreadcrumbBackToPipeline(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.openFirstCard();
        page.clickBreadcrumbBack();
        Assert.assertTrue(page.isPipelineDisplayed(), "The Pipeline view did not reopen");
    }

    @Test
    public void crm15SwitchToListView(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.switchToListView();
        Assert.assertTrue(page.getRowsCount() > 0, "The list is empty");
    }

    @Test
    public void crm16SwitchBackToKanban(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        page.switchToListView();
        page.switchToKanbanView();
        Assert.assertTrue(page.isPipelineDisplayed(), "The Kanban view did not reopen");
    }

    @Test
    public void crm17TeamSwitcherShown(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        Assert.assertTrue(page.getTeamText().contains("All Teams"), "The team filter is not displayed");
    }

    @Test
    public void crm18NewButtonVisible(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        Assert.assertTrue(page.isNewButtonDisplayed(), "The New button is not displayed");
    }

    @Test
    public void crm19GenerateButtonVisible(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        Assert.assertTrue(page.isGenerateButtonDisplayed(), "The Generate button is not displayed");
    }

    @Test
    public void crm20ViewSwitcherHasAllViews(){
        driver.get(origin + "/odoo/crm");
        CrmPages page = new CrmPages(driver);
        Assert.assertEquals(page.getViewsCount(), 7, "Unexpected number of views: " + page.getViewsCount());
    }
}
