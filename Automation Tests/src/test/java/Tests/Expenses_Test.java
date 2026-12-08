package Tests;

import base.BaseTest;
import pages.Expenses;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class Expenses_Test extends BaseTest {

    Expenses expensesPage;

    @BeforeMethod
    public void setup() {
        startBrowser();
        driver.manage().window().maximize();
        expensesPage = new Expenses(driver);
        expensesPage.open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    @Test(priority = 1)
    public void expensesPageOpens() {
        Assert.assertEquals(expensesPage.getTitle(), "My Expenses");
        Assert.assertTrue(expensesPage.isUploadVisible());
        Assert.assertTrue(expensesPage.isNewVisible());
        Assert.assertTrue(expensesPage.getRowsCount() > 0);
    }

    @Test(priority = 2)
    public void uploadButtonWorks() {
        Assert.assertTrue(expensesPage.isUploadVisible());
        Assert.assertTrue(expensesPage.isUploadEnabled());
        Assert.assertTrue(expensesPage.hasFileInput(), "Upload has no file input");
    }

    @Test(priority = 3)
    public void newButtonOpensForm() {
        expensesPage.clickNew();
        Assert.assertTrue(expensesPage.getCurrentUrl().endsWith("/expenses/new"));
    }

    @Test(priority = 4)
    public void saveWithoutRequiredField() {
        expensesPage.clickNew();
        expensesPage.clearEmployee();
        expensesPage.clickSave();
        Assert.assertEquals(expensesPage.getNotificationText(), "Missing required fields");
        Assert.assertTrue(expensesPage.isEmployeeMarkedInvalid());
        Assert.assertTrue(expensesPage.getCurrentUrl().endsWith("/expenses/new"), "The expense was saved but it should not");
    }

    @Test(priority = 5)
    public void saveWithRequiredFields() {
        expensesPage.clickNew();
        expensesPage.fillDescription("Automation Test Expense");
        expensesPage.clickSave();
        Assert.assertTrue(expensesPage.waitUntilSaved(), "The expense was not saved");
        Assert.assertEquals(expensesPage.getDescriptionValue(), "Automation Test Expense");
    }

    @Test(priority = 6)
    public void filterWorks() {
        expensesPage.applyFilter("Paid by Company");
        List<String> modes = expensesPage.getPaymentModesWhenAllContain("Paid by Company");
        Assert.assertFalse(modes.isEmpty(), "No rows after the filter");
        for (String mode : modes) {
            Assert.assertTrue(mode.contains("Paid by Company"), "Row does not match the filter: " + mode);
        }
    }

    @Test(priority = 7)
    public void searchWorks() {
        expensesPage.search("Lunch");
        List<String> names = expensesPage.getDescriptionsWhenAllContain("Lunch");
        Assert.assertFalse(names.isEmpty(), "No rows after the search");
        for (String name : names) {
            Assert.assertTrue(name.toLowerCase().contains("lunch"), "Row does not match the search: " + name);
        }
    }

    @Test(priority = 8)
    public void openExpense() {
        String description = expensesPage.getFirstDescription();
        expensesPage.openFirstExpense();
        Assert.assertEquals(expensesPage.getDescriptionValue(), description);
    }

}
