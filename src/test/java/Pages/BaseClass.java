package Pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.time.Duration;

public class BaseClass {
    protected static WebDriver driver;
    protected static WebDriverWait wait;

    private static final String BASE_URL = "http://localhost/opencart";
    private static final int IMPLICIT_WAIT = 10;
    private static final int EXPLICIT_WAIT = 15;

    public BaseClass(WebDriver driver) {
        // Constructor for Page Objects
    }

    public BaseClass() {
        // Default constructor
    }

    @BeforeSuite
    public synchronized void setUp() {
        if (driver == null) {
            try {
                WebDriverManager.chromedriver().setup();

                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-blink-features=AutomationControlled");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-gpu");
                options.addArguments("--remote-allow-origins=*");
                options.addArguments("--disable-extensions");

                // Prevent browser crashes
                options.addArguments("--disable-software-rasterizer");
                options.addArguments("--disable-features=VizDisplayCompositor");

                driver = new ChromeDriver(options);
                wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_WAIT));
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
                driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
                driver.manage().window().maximize();

                System.out.println("✓✓✓ Browser initialized successfully ✓✓✓");
            } catch (Exception e) {
                System.out.println("❌❌❌ Error initializing browser: " + e.getMessage());
                throw new RuntimeException("Failed to initialize WebDriver", e);
            }
        }
    }

    @AfterSuite
    public synchronized void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                driver = null;
                wait = null;
                System.out.println("✓✓✓ Browser closed successfully ✓✓✓");
            } catch (Exception e) {
                System.out.println("⚠ Error closing browser: " + e.getMessage());
            }
        }
    }

    // Wait Methods
    public WebElement waitForElement(WebElement element) {
        try {
            return wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            System.out.println("⚠ Element not visible: " + e.getMessage());
            throw e;
        }
    }

    public void waitForElementToBeClickable(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            System.out.println("⚠ Element not clickable: " + e.getMessage());
            throw e;
        }
    }

    public void waitForElementPresence(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (Exception e) {
            System.out.println("⚠ Element not present: " + e.getMessage());
            throw e;
        }
    }

    public void waitForInvisibility(WebElement element) {
        try {
            wait.until(ExpectedConditions.invisibilityOf(element));
        } catch (Exception e) {
            System.out.println("⚠ Element did not become invisible: " + e.getMessage());
            throw e;
        }
    }

    public void waitForElementToBeVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            System.out.println("⚠ Element not visible: " + e.getMessage());
            throw e;
        }
    }

    // Click Methods
    public void click(WebElement element) {
        try {
            waitForElementToBeClickable(element);
            element.click();
        } catch (Exception e) {
            System.out.println("⚠ Error clicking element: " + e.getMessage());
            throw e;
        }
    }

    // Send Keys Methods
    public void sendKeys(WebElement element, String text) {
        try {
            waitForElement(element);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            System.out.println("⚠ Error sending keys: " + e.getMessage());
            throw e;
        }
    }

    // Get Text Method
    public String getText(WebElement element) {
        try {
            return waitForElement(element).getText();
        } catch (Exception e) {
            System.out.println("⚠ Error getting text: " + e.getMessage());
            return "";
        }
    }

    // Is Element Displayed Method
    public boolean isElementDisplayed(WebElement element) {
        try {
            return waitForElement(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Dropdown Methods
    public void selectDropdownByValue(WebElement element, String value) {
        try {
            waitForElement(element);
            new Select(element).selectByValue(value);
        } catch (Exception e) {
            System.out.println("⚠ Error selecting dropdown by value: " + e.getMessage());
            throw e;
        }
    }

    public void selectDropdownByText(WebElement element, String text) {
        try {
            waitForElement(element);
            new Select(element).selectByVisibleText(text);
        } catch (Exception e) {
            System.out.println("⚠ Error selecting dropdown by text: " + e.getMessage());
            throw e;
        }
    }

    public void selectDropdownByIndex(WebElement element, int index) {
        try {
            waitForElement(element);
            new Select(element).selectByIndex(index);
        } catch (Exception e) {
            System.out.println("⚠ Error selecting dropdown by index: " + e.getMessage());
            throw e;
        }
    }

    // Navigate Methods
    public void navigateTo(String url) {
        if (driver == null) {
            throw new RuntimeException("❌ WebDriver is null! setUp() was not called properly.");
        }
        try {
            driver.navigate().to(url);
        } catch (Exception e) {
            System.out.println("⚠ Error navigating to URL: " + e.getMessage());
            throw e;
        }
    }

    public String getCurrentUrl() {
        if (driver == null) {
            throw new RuntimeException("❌ WebDriver is null!");
        }
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            System.out.println("⚠ Error getting current URL: " + e.getMessage());
            return "";
        }
    }

    public String getPageTitle() {
        if (driver == null) {
            throw new RuntimeException("❌ WebDriver is null!");
        }
        try {
            return driver.getTitle();
        } catch (Exception e) {
            System.out.println("⚠ Error getting page title: " + e.getMessage());
            return "";
        }
    }

    // Utility method to refresh page
    protected void refreshPage() {
        try {
            driver.navigate().refresh();
        } catch (Exception e) {
            System.out.println("⚠ Error refreshing page: " + e.getMessage());
        }
    }

    // Utility method to check if driver is alive
    protected boolean isDriverAlive() {
        try {
            driver.getCurrentUrl();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}