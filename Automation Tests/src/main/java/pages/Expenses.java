package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Expenses {

    private WebDriver driver;
    private WebDriverWait wait;
    private WebDriverWait longWait;

    private final By expensesApp = By.cssSelector("a.o_app[data-menu-xmlid='hr_expense.menu_hr_expense_root']");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");
    private final By uploadButton = By.cssSelector("button.o_button_upload_expense");
    private final By fileInput = By.cssSelector("input[type='file']");
    private final By newButton = By.cssSelector("button.o_list_button_add");
    private final By rows = By.cssSelector(".o_data_row");
    private final By descriptionCells = By.cssSelector(".o_data_row td[name='name']");
    private final By paymentModeCells = By.cssSelector(".o_data_row td[name='payment_mode']");
    private final By searchInput = By.cssSelector(".o_searchview_input");
    private final By searchFacets = By.cssSelector(".o_searchview_facet");
    private final By filterToggle = By.cssSelector(".o_searchview_dropdown_toggler");
    private final By descriptionField = By.cssSelector(".o_field_widget[name='name'] input");
    private final By employeeField = By.cssSelector(".o_field_widget[name='employee_id'] input");
    private final By invalidEmployee = By.cssSelector(".o_field_widget[name='employee_id'].o_field_invalid");
    private final By saveButton = By.cssSelector("button.o_form_button_save");
    private final By notification = By.cssSelector(".o_notification");

    public Expenses(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.longWait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    private WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void open() {
        driver.get("https://master.odoo.com/saas_master/demo/");
        longWait.until(ExpectedConditions.elementToBeClickable(expensesApp)).click();
        waitForVisible(uploadButton);
    }

    public String getTitle() {
        return waitForVisible(breadcrumb).getText();
    }

    public boolean isUploadVisible() {
        return waitForVisible(uploadButton).isDisplayed();
    }

    public boolean isUploadEnabled() {
        return waitForClickable(uploadButton).isEnabled();
    }

    public boolean hasFileInput() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(fileInput)) != null;
    }

    public boolean isNewVisible() {
        return waitForVisible(newButton).isDisplayed();
    }

    public int getRowsCount() {
        waitForVisible(rows);
        return driver.findElements(rows).size();
    }

    public void clickNew() {
        waitForClickable(newButton).click();
        waitForVisible(descriptionField);
    }

    public void fillDescription(String text) {
        waitForVisible(descriptionField).sendKeys(text);
    }

    public void clearEmployee() {
        WebElement field = waitForVisible(employeeField);
        field.click();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
    }

    public void clickSave() {
        waitForClickable(saveButton).click();
    }

    public String getNotificationText() {
        return waitForVisible(notification).getText();
    }

    public boolean isEmployeeMarkedInvalid() {
        return waitForVisible(invalidEmployee).isDisplayed();
    }

    public boolean waitUntilSaved() {
        return wait.until(d -> !d.getCurrentUrl().endsWith("/new") && d.getCurrentUrl().contains("/expenses/"));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void applyFilter(String filterName) {
        waitForClickable(filterToggle).click();

        By item = By.xpath("//div[contains(@class,'dropdown-item') and normalize-space()='" + filterName + "']");
        waitForClickable(item).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchFacets));
    }

    public List<String> getPaymentModesWhenAllContain(String text) {
        try {
            wait.until(d -> {
                List<WebElement> cells = d.findElements(paymentModeCells);
                if (cells.isEmpty()) return false;
                for (WebElement c : cells) {
                    if (!c.getText().contains(text)) return false;
                }
                return true;
            });
        } catch (org.openqa.selenium.TimeoutException ignored) {

        }
        return readTexts(paymentModeCells);
    }

    public void search(String text) {
        WebElement input = waitForVisible(searchInput);
        input.sendKeys(text, Keys.ENTER);

        wait.until(d -> {
            List<WebElement> facets = d.findElements(searchFacets);

            for (WebElement f : facets) {
                if (f.getText().toLowerCase().contains(text.toLowerCase())) {
                    return true;
                }
            }

            return false;
        });
    }

    public List<String> getDescriptionsWhenAllContain(String text) {
        try {
            wait.until(d -> {
                List<WebElement> cells = d.findElements(descriptionCells);
                if (cells.isEmpty()) return false;
                for (WebElement c : cells) {
                    if (!c.getText().toLowerCase().contains(text.toLowerCase())) return false;
                }
                return true;
            });
        } catch (org.openqa.selenium.TimeoutException ignored) {

        }
        return readTexts(descriptionCells);
    }

    public String getFirstDescription() {
        waitForVisible(descriptionCells);
        return driver.findElements(descriptionCells).get(0).getText();
    }

    public void openFirstExpense() {
        waitForVisible(descriptionCells);
        driver.findElements(descriptionCells).get(0).click();
        wait.until(ExpectedConditions.urlMatches(".*/expenses/\\d+$"));
    }

    public String getDescriptionValue() {
        return waitForVisible(descriptionField).getAttribute("value");
    }

    private List<String> readTexts(By locator) {
        List<String> texts = new ArrayList<>();
        for (WebElement e : driver.findElements(locator)) {
            texts.add(e.getText());
        }
        return texts;
    }
}
