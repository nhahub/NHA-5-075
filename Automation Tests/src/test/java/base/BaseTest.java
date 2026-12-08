package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Locale;

public abstract class BaseTest {
    protected static final String DEMO_URL = "https://master.odoo.com/saas_master/demo/";

    protected WebDriver driver;

    protected final void startBrowser(String... arguments) {
        driver = createBrowser(arguments);
    }

    protected final void startBrowserFor(String browser) {
        driver = browser.isBlank() ? createBrowser() : createBrowserFor(browser);
    }

    public static WebDriver createBrowser(String... arguments) {
        return createBrowserFor(System.getProperty("browser", "edge"), arguments);
    }

    private static WebDriver createBrowserFor(String browser, String... arguments) {
        browser = browser.trim().toLowerCase(Locale.ROOT);
        return switch (browser) {
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.addArguments(arguments);
                yield new EdgeDriver(options);
            }
            case "chrome", "chrome-headless" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments(arguments);
                if (browser.equals("chrome-headless")) {
                    options.addArguments("--headless=new", "--window-size=1440,900");
                }
                yield new ChromeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.addArguments(arguments);
                yield new FirefoxDriver(options);
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Choose edge, chrome, chrome-headless, or firefox.");
        };
    }

    protected final void closeBrowser() {
        WebDriver current = driver;
        driver = null;
        if (current != null) {
            current.quit();
        }
    }
}
