package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage extends BaseClass {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @FindBy(id = "input-email")
    private WebElement emailField;

    @FindBy(id = "input-password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[contains(text(), 'Login')]")
    private WebElement loginButton;

    // Multiple selectors for success message (try different variations)
    @FindBy(xpath = "//div[@class='alert alert-success']")
    private WebElement successAlert1;

    @FindBy(xpath = "//div[contains(@class, 'alert-success')]")
    private WebElement successAlert2;

    @FindBy(xpath = "//div[@id='alert']")
    private WebElement successAlert3;

    // Error message selectors
    @FindBy(xpath = "//div[@class='alert alert-danger']")
    private WebElement errorAlert;

    public LoginPage(WebDriver driver) {
        super();
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void navigateTo() {
        try {
            navigateTo("http://localhost/opencart/index.php?route=account/login");
            System.out.println("✓ Navigated to Login page");
        } catch (Exception e) {
            System.out.println("❌ Error navigating to login page: " + e.getMessage());
            throw e;
        }
    }

    public void loginWithCredentials(String email, String password) {
        try {
            System.out.println("Attempting login with email: " + email);

            waitForElement(emailField);
            sendKeys(emailField, email);

            waitForElement(passwordField);
            sendKeys(passwordField, password);

            waitForElementToBeClickable(loginButton);
            click(loginButton);

            System.out.println("✓ Login credentials submitted for email: " + email);

            // Give the page time to process
            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("❌ Login error: " + e.getMessage());
            throw new RuntimeException("Failed to submit login credentials", e);
        }
    }

    public boolean isLoginSuccessful() {
        try {
            // Method 1: Check for success alert
            if (checkForSuccessAlert()) {
                System.out.println("✓ Success alert detected");
                return true;
            }

            // Method 2: Check if redirected to account page (most reliable)
            if (isRedirectedToAccountPage()) {
                System.out.println("✓ Redirected to account page - login successful");
                return true;
            }

            // Method 3: Check if error alert is present
            if (isErrorAlertPresent()) {
                System.out.println("❌ Error alert detected - login failed");
                return false;
            }

            System.out.println("⚠ Could not determine login status");
            return false;

        } catch (Exception e) {
            System.out.println("⚠ Error checking login status: " + e.getMessage());
            return false;
        }
    }

    private boolean checkForSuccessAlert() {
        try {
            // Try multiple success alert XPath variations
            try {
                wait.until(ExpectedConditions.visibilityOf(successAlert1));
                return true;
            } catch (Exception e1) {
                try {
                    wait.until(ExpectedConditions.visibilityOf(successAlert2));
                    return true;
                } catch (Exception e2) {
                    try {
                        wait.until(ExpectedConditions.visibilityOf(successAlert3));
                        return true;
                    } catch (Exception e3) {
                        return false;
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isRedirectedToAccountPage() {
        try {
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            // Check if URL changed from login page to account/dashboard
            if (!currentUrl.contains("account/login") && currentUrl.contains("localhost/opencart")) {
                // Additional check: verify we're on an account-related page
                return currentUrl.contains("account") ||
                        currentUrl.contains("dashboard") ||
                        currentUrl.contains("profile");
            }
            return false;
        } catch (Exception e) {
            System.out.println("⚠ Error checking redirect: " + e.getMessage());
            return false;
        }
    }

    private boolean isErrorAlertPresent() {
        try {
            WebElement error = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[@class='alert alert-danger']")));
            String errorText = error.getText();
            System.out.println("Error message: " + errorText);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnLoginPage() {
        try {
            return isElementDisplayed(emailField) && isElementDisplayed(loginButton);
        } catch (Exception e) {
            System.out.println("⚠ Not on login page: " + e.getMessage());
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return getText(errorAlert);
        } catch (Exception e) {
            return "No error message found";
        }
    }

    public String getPageTitle() {
        return super.getPageTitle();
    }

    public String getCurrentUrl() {
        return super.getCurrentUrl();
    }
}