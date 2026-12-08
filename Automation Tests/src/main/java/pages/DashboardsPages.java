package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DashboardsPages {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By spreadsheet = By.cssSelector(".o-spreadsheet");
    private final By dashboardNames = By.cssSelector(".o_dashboard_name");
    private final By breadcrumb = By.cssSelector(".o_breadcrumb");
    private final By periodButton = By.xpath("//button[normalize-space()='Last 90 Days']");
    private final By shareButton = By.xpath("//button[normalize-space()='Share']");

    public DashboardsPages(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public Boolean isDashboardDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(spreadsheet)).isDisplayed();
    }

    public String getBreadcrumbText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    public int getDashboardsCount(){
        wait.until(ExpectedConditions.presenceOfElementLocated(dashboardNames));
        return driver.findElements(dashboardNames).size();
    }

    public void clickDashboard(int index){
        wait.until(ExpectedConditions.presenceOfElementLocated(dashboardNames));
        String oldUrl = driver.getCurrentUrl();
        List<WebElement> dashboards = driver.findElements(dashboardNames);
        dashboards.get(index).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldUrl)));
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public Boolean isPeriodButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(periodButton)).isDisplayed();
    }

    public Boolean isShareButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shareButton)).isDisplayed();
    }

    public String getPageTitle(){
        wait.until(d -> !d.getTitle().isEmpty() && !d.getTitle().equals("Odoo"));
        return driver.getTitle();
    }

    public String getDashboardsText(){
        wait.until(ExpectedConditions.presenceOfElementLocated(dashboardNames));
        StringBuilder text = new StringBuilder();
        for (WebElement item : driver.findElements(dashboardNames)) {
            text.append(item.getText()).append(" ");
        }
        return text.toString();
    }
}
