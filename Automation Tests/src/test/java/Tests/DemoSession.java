package Tests;

import base.BaseTest;
import com.tfp.config.Config;
import com.tfp.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

public final class DemoSession {
    private static WebDriver driver;
    private static String currentUser;

    private DemoSession() {}

    public static synchronized WebDriver driver() {
        if (driver == null) start();
        return driver;
    }

    private static void start() {
        if (Boolean.getBoolean("headless")) {
            driver = BaseTest.createBrowser("--window-size=1920,1080", "--headless=new");
        } else {
            driver = BaseTest.createBrowser("--window-size=1920,1080");
        }
        try {
            initializeDemo();
        } catch (RuntimeException | Error failure) {
            try {
                quit();
            } catch (RuntimeException cleanupFailure) {
                failure.addSuppressed(cleanupFailure);
            }
            throw failure;
        }
    }

    private static void initializeDemo() {
        driver.manage().window().maximize();

        if (Config.useDemo()) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            driver.get(Config.demoUrl());
            wait.until(ExpectedConditions.urlContains("/odoo"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".o_home_menu, .o_main_navbar")));
            Config.setBaseUrl(driver.getCurrentUrl().split("/odoo")[0]);
        }

        currentUser = Config.useDemo() ? Config.adminUser() : null;
    }

    public static synchronized void loginAs(String user, String password) {
        WebDriver d = driver();
        if (user.equals(currentUser)) return;
        logout();
        new LoginPage(d) {
            @Override
            public int addressCount() {
                return 0;
            }

            @Override
            public boolean fill(String name, String testUser) {
                return false;
            }

            @Override
            public List<String> rowTexts() {
                return List.of();
            }

            @Override
            public void openFirstInvoice() {

            }
        }.loginAs(user, password);
        currentUser = user;
    }

    public static synchronized void logout() {
        WebDriver d = driver();
        d.get(Config.baseUrl() + "/web/login" + Config.dbQuery());
        if (!d.findElements(By.id("login")).isEmpty()) {
            currentUser = null;
            return;
        }
        ((JavascriptExecutor) d).executeScript(
                "var f=document.createElement('form');f.method='POST';"
                        + "f.action='/web/session/logout?redirect=/web/login';"
                        + "var t=(window.odoo&&odoo.csrf_token)||(document.querySelector('input[name=csrf_token]')||{}).value;"
                        + "if(t){var i=document.createElement('input');i.type='hidden';i.name='csrf_token';i.value=t;f.appendChild(i);}"
                        + "document.body.appendChild(f);f.submit();");
        new WebDriverWait(d, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("login")));
        currentUser = null;
    }

    public static synchronized void saveScreenshot(String name) {
        if (driver == null) return;
        try {
            Path dir = Path.of("screenshots");
            Files.createDirectories(dir);
            Files.write(dir.resolve(name + ".png"), ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
        } catch (Exception ignored) {

        }
    }

    public static synchronized void quit() {
        WebDriver current = driver;
        driver = null;
        currentUser = null;
        Config.setBaseUrl(null);
        if (current != null) {
            current.quit();
        }
    }
}
