package Tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class ToDo extends BaseTest {
    String todoName = "Test To-do QA";
    String editedName = "Test To-do QA Edited";

    @Test
    public void goToOdooToDo() {

        startBrowser("--window-size=1440,900");
        driver.get(DEMO_URL);

        todoOdoo();
    }

    @Test(dependsOnMethods = "goToOdooToDo")
    public void createTodoTest() {
        createTodo();
    }

    @Test(dependsOnMethods = "createTodoTest")
    public void editTodoTest() {
        editTodo();
    }

    @Test(dependsOnMethods = "editTodoTest")
    public void searchTodoTest() {
        searchTodo();
    }

    @Test(dependsOnMethods = "searchTodoTest")
    public void completeTodoTest() {
        completeTodo();
    }

    @Test(dependsOnMethods = "completeTodoTest")
    public void deleteTodoTest() {
        deleteTodo();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    public void todoOdoo() {
        By todoLink = By.cssSelector("[href=\"/odoo/to-do\"]");
        WebElement linkDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(todoLink));
        linkDriver.click();

        By newButton = By.cssSelector(".o-kanban-button-new");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newButton));
    }

    public void createTodo() {
        clickNew();

        By titleBox = By.cssSelector("input[placeholder='e.g. Send Invitations']");
        WebElement titleDriver;
        try {
            titleDriver = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(titleBox));
        } catch (TimeoutException e) {

            clickNew();
            titleDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(ExpectedConditions.presenceOfElementLocated(titleBox));
        }((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", titleDriver);
        titleDriver.sendKeys(todoName);
        driver.findElement(By.cssSelector("button.o_kanban_add")).click();

        By myTask = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + todoName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myTask));
    }

    public void editTodo() {
        openTask(todoName);

        By titleBox = By.cssSelector(".o_form_sheet textarea");
        WebElement titleDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(titleBox));
        titleDriver.clear();
        titleDriver.sendKeys(editedName);
        saveTodo(editedName);
        backToList();

        By myTask = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + editedName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myTask));
    }

    public void completeTodo() {
        openTask(editedName);

        By moreButton = By.xpath("//button[normalize-space(.)='...']");
        WebElement moreDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(moreButton));
        moreDriver.click();
        By doneItem = By.xpath("//*[contains(@class,'dropdown-item')]"
                + "[normalize-space(.)='Done']");
        WebElement doneDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(doneItem));
        doneDriver.click();

        By doneStage = By.xpath("//button[contains(@class,'o_arrow_button')]"
                + "[normalize-space(.)='Done']");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.attributeContains(doneStage, "class",
                        "o_arrow_button_current"));

        backToList();
    }

    public void searchTodo() {

        if (driver.getCurrentUrl().contains("/to-do/")) {
            backToList();
        }
        By searchBox = By.cssSelector("input.o_searchview_input");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver.sendKeys(editedName);
        searchDriver.sendKeys(Keys.ENTER);

        By chip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + editedName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(chip));
        By myTask = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + editedName + "')]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myTask));

        By removeChip = By.xpath("//*[contains(@class,'o_searchview_facet')]"
                + "[contains(.,'" + editedName + "')]"
                + "//*[contains(@class,'o_facet_remove')]");
        driver.findElement(removeChip).click();
    }

    public void deleteTodo() {

        String deleteName = "Test To-do Delete QA";
        clickNew();
        By titleBox = By.cssSelector("input[placeholder='e.g. Send Invitations']");
        WebElement titleDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(titleBox));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", titleDriver);
        titleDriver.sendKeys(deleteName);
        driver.findElement(By.cssSelector("button.o_kanban_add")).click();

        By myCard = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + deleteName + "')]");
        WebElement cardDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myCard));
        WebElement menuButton = cardDriver.findElement(
                By.cssSelector("button[title='Dropdown menu']"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", menuButton);
        By deleteItem = By.xpath("//*[contains(@class,'dropdown-item')]"
                + "[normalize-space(.)='Delete']");
        WebElement deleteDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(deleteItem));
        deleteDriver.click();

        By confirmDelete = By.cssSelector(".o_dialog .btn-danger");
        WebElement confirmDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(confirmDelete));
        confirmDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(myCard));
    }

    public void clickNew() {

        By newButton = By.cssSelector(".o-kanban-button-new");
        WebElement newDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newButton));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", newDriver);
    }

    public void openTask(String name) {
        By myTask = By.xpath("//*[contains(@class,'o_kanban_record')]"
                + "[contains(.,'" + name + "')]");
        WebElement taskDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(myTask));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", taskDriver);
        By form = By.cssSelector(".o_todo_form_view");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(form));
    }

    public void saveTodo(String name) {
        By saveButton = By.cssSelector(".o_form_button_save");
        WebElement saveDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(saveButton));
        saveDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".o_last_breadcrumb_item"), name));
    }

    public void backToList() {
        By backLink = By.cssSelector(".o_breadcrumb .o_back_button a");
        WebElement backDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(backLink));
        backDriver.click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector(".o_kanban_renderer")));
    }
}
