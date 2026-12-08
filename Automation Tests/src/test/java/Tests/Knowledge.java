package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import java.util.List;

import java.time.Duration;

public class Knowledge extends BaseTest {
    String articleName = "Test Article QA";
    String articleText = "This article was created by an automated test.";

    @Test
    public void goToOdooKnowledge() {

        startBrowser("--window-size=1440,900");
        driver.get(DEMO_URL);

        knowledgeOdoo();
    }

    @Test(dependsOnMethods = "goToOdooKnowledge")
    public void createArticleTest() {
        createArticle();
    }

    @Test(dependsOnMethods = "createArticleTest")
    public void writeArticleTest() {
        writeArticle();
    }

    @Test(dependsOnMethods = "writeArticleTest")
    public void favoriteArticleTest() {
        favoriteArticle();
    }

    @Test(dependsOnMethods = "favoriteArticleTest")
    public void openArticleTest() {
        openArticle();
    }

    @Test(dependsOnMethods = "openArticleTest")
    public void deleteArticleTest() {
        deleteArticle();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    public void knowledgeOdoo() {
        By knowledgeLink = By.cssSelector("[href=\"/odoo/knowledge\"]");
        WebElement linkDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(knowledgeLink));
        linkDriver.click();

        By newArticle = By.cssSelector(".o_knowledge_create_article");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newArticle));
    }

    public void createArticle() {
        driver.findElement(By.cssSelector(".o_knowledge_create_article")).click();

        By titleBox = By.cssSelector("input[placeholder='Untitled']");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                "".equals(d.findElement(titleBox).getDomProperty("value")));
        WebElement titleDriver = driver.findElement(titleBox);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", titleDriver);
        titleDriver.sendKeys(articleName);

        titleDriver.sendKeys(Keys.TAB);
        saveArticle();

        driver.navigate().refresh();
        By articleLink = articleLink();
        WebElement linkDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(articleLink));
        linkDriver.click();

        WebElement titleAgain = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(titleBox));
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.attributeToBe(titleAgain, "value", articleName));
    }

    public void writeArticle() {

        By body = By.cssSelector(".note-editable.odoo-editor-editable");
        WebElement bodyDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(body));
        bodyDriver.click();
        bodyDriver.sendKeys(articleText);
        saveArticle();

        driver.navigate().refresh();
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(body, articleText));
    }

    public void favoriteArticle() {
        By favorite = By.cssSelector(".o_knowledge_toggle_favorite");
        WebElement favoriteDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(favorite));
        favoriteDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.attributeToBe(favorite, "title",
                        "Remove from favorites"));
    }

    public void openArticle() {

        By otherArticle = By.xpath("//a[contains(@class,'o_article_name')]"
                + "[contains(.,'Helpdesk FAQ')]");
        WebElement otherDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(otherArticle));
        otherDriver.click();

        By titleBox = By.cssSelector("input[placeholder='Untitled']");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                "Helpdesk FAQ".equals(
                        d.findElement(titleBox).getDomProperty("value")));
        openOurArticle();
    }

    public void openOurArticle() {

        By articleLink = articleLink();
        By body = By.cssSelector(".note-editable.odoo-editor-editable");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d -> {
            List<WebElement> links = d.findElements(articleLink);
            if (!links.isEmpty()) {
                links.get(links.size() - 1).click();
            }
            return !d.findElements(body).isEmpty()
                    && d.findElement(body).getText().contains(articleText);
        });
    }

    public void saveArticle() {

        By saveButton = By.cssSelector(".o_form_button_save");
        WebElement saveDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(saveButton));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", saveDriver);
    }

    public void deleteArticle() {

        openOurArticle();

        By moreButton = By.cssSelector("button[title='More actions']");
        WebElement moreDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(moreButton));
        moreDriver.click();
        By trashItem = By.xpath("//*[contains(@class,'dropdown-item')]"
                + "[normalize-space(.)='Move to Trash']");
        WebElement trashDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(trashItem));
        trashDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(articleLink()));
    }

    public By articleLink() {

        return By.xpath("//a[contains(@class,'o_article_name')]"
                + "[normalize-space(.)='" + articleName + "']");
    }
}
