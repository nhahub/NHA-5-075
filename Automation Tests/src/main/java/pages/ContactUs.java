package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactUs {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By nameField = By.name("contact_name");
    private final By emailField = By.name("email_from");
    private final By companyField = By.name("partner_name");
    private final By companySizeDropdown = By.name("company_size");
    private final By messageField = By.name("description");
    private final By sendButton = By.cssSelector("a.s_website_form_send");

    public ContactUs(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void open() {
        driver.get("https://www.odoo.com/contactus");
        waitForVisible(nameField);
    }

    public void fillName(String name) {
        waitForVisible(nameField).sendKeys(name);
    }

    public void fillEmail(String email) {
        waitForVisible(emailField).sendKeys(email);
    }

    public void fillCompany(String company) {
        waitForVisible(companyField).sendKeys(company);
    }

    public void selectCompanySize(int index) {
        new Select(waitForVisible(companySizeDropdown)).selectByIndex(index);
    }

    public void fillMessage(String message) {
        waitForVisible(messageField).sendKeys(message);
    }

    public String getNameValue() {
        return waitForVisible(nameField).getAttribute("value");
    }

    public String getEmailValue() {
        return waitForVisible(emailField).getAttribute("value");
    }

    public String getMessageValue() {
        return waitForVisible(messageField).getAttribute("value");
    }

    public void clickSend() {
        WebElement button = waitForVisible(sendButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getSelectedCompanySize() {
        return new Select(waitForVisible(companySizeDropdown)).getFirstSelectedOption().getText();
    }
}
