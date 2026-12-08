package Tests;

import base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class Discuss extends BaseTest {
    By myMessage = By.cssSelector(".o-selfAuthored .o-mail-Message-richBody");

    @Test
    public void goToOdooDiscuss() {
        startBrowser("--use-fake-ui-for-media-stream",
                "--use-fake-device-for-media-stream");
        driver.get(DEMO_URL);

        discussOdoo();
    }

    @Test(dependsOnMethods = "goToOdooDiscuss")
    public void sendMessageTest() {
        sendMessageBox();
    }

    @Test(dependsOnMethods = "sendMessageTest")
    public void editMessageTest() {
        editMessage();
    }

    @Test(dependsOnMethods = "editMessageTest")
    public void reactionTest() {
        addReaction();
    }

    @Test(dependsOnMethods = "reactionTest")
    public void pinMessageTest() {
        pinMessage();
    }

    @Test(dependsOnMethods = "pinMessageTest")
    public void bookmarkMessageTest() {
        bookmarkMessage();
    }

    @Test(dependsOnMethods = "bookmarkMessageTest")
    public void markUnreadTest() {
        markUnread();
    }

    @Test(dependsOnMethods = "markUnreadTest")
    public void searchMessageTest() {
        searchMessages();
    }

    @Test(dependsOnMethods = "searchMessageTest")
    public void deleteMessageTest() {
        deleteMessage();
    }

    @Test(dependsOnMethods = "deleteMessageTest")
    public void replyMessageTest() {
        replyMessage();
    }

    @Test(dependsOnMethods = "replyMessageTest")
    public void searchConversationTest() {
        searchConversation();
    }

    @Test(dependsOnMethods = "searchConversationTest")
    public void muteConversationTest() {
        muteConversation();
    }

    @Test(dependsOnMethods = "muteConversationTest")
    public void startCallTest() {
        startCall();
    }

    @Test(dependsOnMethods = "startCallTest")
    public void newChannelTest() {
        newChannel();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        closeBrowser();
    }

    public void discussOdoo() {By discussLink = By.cssSelector("[href=\"/odoo/discuss\"]");
        WebElement discussDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(discussLink));
        discussDriver.click();
    }

    public void sendMessageBox() {
        By messageBox = By.cssSelector("textarea.o-mail-Composer-input");
        WebElement messageDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(messageBox));
        messageDriver.sendKeys("Hello, this is a test message!");
        messageDriver.sendKeys(Keys.ENTER);
    }

    public void messageMenu(By message, String optionName) {
        WebElement messageDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(message));
        Actions actions = new Actions(driver);
        actions.contextClick(messageDriver).perform();
        By option = By.cssSelector("[name=\"" + optionName + "\"]");
        WebElement optionDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(option));
        optionDriver.click();
    }

    public void editMessage() {

        By myMessage = By.cssSelector(".o-selfAuthored .o-mail-Message-richBody");

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        myMessage, "Hello, this is a test message!"));

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".o-mail-Thread"), "Not quite"));

        WebElement messageDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(myMessage));
        Actions actions = new Actions(driver);
        actions.contextClick(messageDriver).perform();
        By editOption = By.cssSelector("[data-icon=\"edit\"]");
        WebElement editDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(editOption));
        editDriver.click();
        By editBox = By.cssSelector("[placeholder=\"Message OdooBot…\"]");
        WebElement editDriver2 = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(editBox));
        editDriver2.clear();
        editDriver2.sendKeys("This is an edited message!");
        editDriver2.sendKeys(Keys.ENTER);
    }

    public void addReaction() {

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        myMessage, "This is an edited message!"));
        messageMenu(myMessage, "reaction");

        By emoji = By.cssSelector(".o-EmojiPicker-content .o-Emoji");
        WebElement emojiDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(emoji));
        emojiDriver.click();

        By reaction = By.cssSelector(".o-selfAuthored .o-mail-MessageReaction");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(reaction));
    }

    public void pinMessage() {
        messageMenu(myMessage, "pin");

        By confirmPin = By.cssSelector(".modal .btn-primary");
        WebElement confirmDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(confirmPin));
        confirmDriver.click();

        By pinnedButton = By.cssSelector("[name=\"pinned-messages\"]");
        WebElement pinnedDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(pinnedButton));
        pinnedDriver.click();
        By panel = By.cssSelector(".o-mail-DiscussContent-panelContainer");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        panel, "This is an edited message!"));

        driver.findElement(pinnedButton).click();
    }

    public void bookmarkMessage() {
        messageMenu(myMessage, "add-bookmark");

        By bookmarkIcon = By.cssSelector(".o-selfAuthored [data-icon=\"bookmark\"]");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.presenceOfElementLocated(bookmarkIcon));
    }

    public void markUnread() {
        messageMenu(myMessage, "set-new-message-separator");

        By newLine = By.cssSelector(".o-mail-Thread-newMessage");
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(newLine));
    }

    public void searchMessages() {

        By searchButton = By.cssSelector("[name=\"search-messages\"]");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchButton));
        searchDriver.click();
        By searchBox = By.cssSelector(".o-mail-SearchMessageInput input");
        WebElement searchDriver2 = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver2.sendKeys("This is an edited message!");

        By result = By.cssSelector(".o-mail-SearchMessageResult");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(
                        result, "This is an edited message!"));

        driver.findElement(searchButton).click();
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.invisibilityOfElementLocated(result));
    }

    public void deleteMessage() {

        messageMenu(myMessage, "delete");

        By confirmDelete = By.cssSelector(".modal .btn-danger");
        WebElement confirmDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(confirmDelete));
        confirmDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.invisibilityOfElementLocated(myMessage));
    }

    public void replyMessage() {

        By botMessage = By.cssSelector(
                ".o-mail-Message:not(.o-selfAuthored) .o-mail-Message-richBody");
        messageMenu(botMessage, "reply-to");
        By messageBox = By.cssSelector("textarea.o-mail-Composer-input");
        WebElement replyDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(messageBox));
        replyDriver.sendKeys("This is a reply!");
        replyDriver.sendKeys(Keys.ENTER);

        By quote = By.cssSelector(".o-mail-MessageInReply-author");
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.textToBePresentInElementLocated(quote, "OdooBot"));
    }

    public void searchConversation() {

        By searchBox = By.cssSelector("input[placeholder=\"Search Conversation\"]");
        WebElement searchDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(searchBox));
        searchDriver.sendKeys("Marc");
        By marcChat = By.xpath("//button[contains(@class,'o-mail-NotificationItem')]"
                + "[contains(.,'Marc Demo')]");
        By botChat = By.xpath("//button[contains(@class,'o-mail-NotificationItem')]"
                + "[contains(.,'OdooBot')]");

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(marcChat));
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(botChat));

        searchDriver.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(botChat));
    }

    public void muteConversation() {
        By bell = By.cssSelector("[name=\"notification-settings\"]");
        WebElement bellDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(bell));
        bellDriver.click();
        By muteForever = By.xpath(
                "//span[normalize-space(.)='Until I turn it back on']");
        WebElement muteDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(muteForever));
        muteDriver.click();

        driver.findElement(bell).click();
        By unmute = By.xpath("//span[normalize-space(.)='Unmute Conversation']");
        WebElement unmuteDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(unmute));
        unmuteDriver.click();

        driver.findElement(bell).click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(unmute));
        driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
    }

    public void startCall() {
        driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
        By channelsTab = By.cssSelector(
                "button.o-mail-MessagingMenu-tab[aria-label=\"Channels\"]");
        WebElement tabDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(channelsTab));
        tabDriver.click();
        By generalChannel = By.xpath(
                "//button[contains(@class,'o-mail-NotificationItem')]"
                        + "[starts-with(normalize-space(.), 'General')]");
        WebElement channelDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(generalChannel));
        channelDriver.click();
        By startCall = By.cssSelector("button[name=\"call\"]");
        WebElement callDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(startCall));
        callDriver.click();
        By disconnect = By.cssSelector("button[name=\"disconnect\"]");

        if (!appearsIn(disconnect, 15)) {
            callDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(ExpectedConditions.elementToBeClickable(startCall));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", callDriver);
        }
        WebElement leaveDriver = new WebDriverWait(driver, Duration.ofSeconds(60))
                .until(ExpectedConditions.presenceOfElementLocated(disconnect));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", leaveDriver);
        new WebDriverWait(driver, Duration.ofSeconds(60)).until(
                ExpectedConditions.invisibilityOfElementLocated(disconnect));
    }
public boolean appearsIn(By locator, int seconds) {
    try {
        new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
        return true;
    } catch (TimeoutException e) {
        return false;
    }
}

    public void newChannel() {

        By newChannelButton = By.cssSelector("button[title=\"New channel\"]");
        WebElement buttonDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newChannelButton));
        buttonDriver.click();

        By newButton = By.xpath("//button[normalize-space(.)='New']");
        WebElement newDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(newButton));
        newDriver.click();
        By nameBox = By.cssSelector("input[placeholder=\"e.g. support\"]");
        WebElement nameDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(nameBox));
        nameDriver.sendKeys("Test Channel");
        By saveButton = By.cssSelector(".o_form_button_save");
        WebElement saveDriver = new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.elementToBeClickable(saveButton));
        saveDriver.click();

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(saveButton));
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                ExpectedConditions.attributeToBe(nameBox, "value", "Test Channel"));
    }
}
