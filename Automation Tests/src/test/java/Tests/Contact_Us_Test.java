package Tests;

import base.BaseTest;
import pages.ContactUs;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Contact_Us_Test extends BaseTest {

    ContactUs contactPage;

    @BeforeMethod
    public void setup() {
        startBrowser();
        driver.manage().window().maximize();
        contactPage = new ContactUs(driver);
        contactPage.open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    private void assertNotSent() {
        Assert.assertFalse(contactPage.getCurrentUrl().contains("thank-you"),
                "The form was sent but it should have been blocked");
        Assert.assertTrue(contactPage.getCurrentUrl().contains("contactus"));
    }

    @Test(priority = 1)
    public void fillFormFields() {
        contactPage.fillName("Test User");
        contactPage.fillEmail("test@example.com");
        contactPage.fillCompany("Test Company");
        contactPage.fillMessage("This is an automation test");

        Assert.assertEquals(contactPage.getNameValue(), "Test User");
        Assert.assertEquals(contactPage.getEmailValue(), "test@example.com");
        Assert.assertEquals(contactPage.getMessageValue(), "This is an automation test");
    }

    @Test(priority = 2)
    public void submitEmptyForm() {
        contactPage.clickSend();
        assertNotSent();
    }

    @Test(priority = 3)
    public void submitWithInvalidEmail() {
        contactPage.fillName("Test User");
        contactPage.fillEmail("wrong-email");
        contactPage.selectCompanySize(1);
        contactPage.fillMessage("This is an automation test");
        contactPage.clickSend();
        assertNotSent();
    }

    @Test(priority = 4)
    public void submitWithoutName() {
        contactPage.fillEmail("test@example.com");
        contactPage.selectCompanySize(1);
        contactPage.fillMessage("This is an automation test");
        contactPage.clickSend();
        assertNotSent();
    }

    @Test(priority = 5)
    public void submitWithoutEmail() {
        contactPage.fillName("Test User");
        contactPage.selectCompanySize(1);
        contactPage.fillMessage("This is an automation test");
        contactPage.clickSend();
        assertNotSent();
    }

    @Test(priority = 6)
    public void submitWithoutMessage() {
        contactPage.fillName("Test User");
        contactPage.fillEmail("test@example.com");
        contactPage.selectCompanySize(1);
        contactPage.clickSend();
        assertNotSent();
    }

    @Test(priority = 7)
    public void submitWithoutCompanySize() {
        contactPage.fillName("Test User");
        contactPage.fillEmail("test@example.com");
        contactPage.fillMessage("This is an automation test");
        contactPage.clickSend();
        assertNotSent();
    }

    @Test(priority = 8)
    public void selectCompanySize() {
        contactPage.selectCompanySize(1);
        Assert.assertFalse(contactPage.getSelectedCompanySize().isEmpty());
    }
}
