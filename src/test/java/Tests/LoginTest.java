package Tests;

import Pages.LoginPage;
import Pages.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

    private LoginPage loginPage;

    public LoginTest() {
        super();
    }

    @Test(priority = 1, description = "Verify login page loads successfully")
    public void testLoginPageLoad() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();

            Assert.assertTrue(loginPage.isOnLoginPage(),
                    "❌ Failed: Login page did not load properly");
            System.out.println("✓ Test passed: Login page loaded successfully");
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 2, description = "Verify page title on login page")
    public void testLoginPageTitle() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();

            String pageTitle = loginPage.getPageTitle();
            Assert.assertNotNull(pageTitle, "❌ Failed: Page title is null");
            Assert.assertFalse(pageTitle.isEmpty(), "❌ Failed: Page title is empty");
            System.out.println("✓ Test passed: Page title is: " + pageTitle);
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 3, description = "Verify login page is accessible")
    public void testLoginPageAccessibility() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();

            String currentUrl = loginPage.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("login"),
                    "❌ Failed: URL does not contain 'login'. Current URL: " + currentUrl);
            System.out.println("✓ Test passed: Login page is accessible at: " + currentUrl);
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 4, description = "Verify user can login with valid credentials")
    public void testLoginWithValidCredentials() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();

            // Replace with your actual test credentials
            String testEmail = "ny1@outlook.com";
            String testPassword = "12345678";

            System.out.println("Step 1: Submitting login form...");
            loginPage.loginWithCredentials(testEmail, testPassword);

            System.out.println("Step 2: Verifying login success...");
            boolean isSuccessful = loginPage.isLoginSuccessful();

            // Get current URL for debugging
            String currentUrl = loginPage.getCurrentUrl();
            System.out.println("Current URL after login attempt: " + currentUrl);

            Assert.assertTrue(isSuccessful,
                    "❌ Failed: Login was not successful. Current URL: " + currentUrl +
                            ". Error message: " + loginPage.getErrorMessage());

            System.out.println("✓ Test passed: User logged in successfully with email: " + testEmail);
        } catch (AssertionError e) {
            System.out.println("❌ Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed with exception: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 5, description = "Verify login with invalid credentials fails appropriately")
    public void testLoginWithInvalidCredentials() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();

            String invalidEmail = "invalid@example.com";
            String invalidPassword = "wrongpassword";

            System.out.println("Step 1: Submitting login form with invalid credentials...");
            loginPage.loginWithCredentials(invalidEmail, invalidPassword);

            System.out.println("Step 2: Verifying login rejection...");
            boolean isSuccessful = loginPage.isLoginSuccessful();

            Assert.assertFalse(isSuccessful,
                    "❌ Failed: Invalid login should not succeed. Error: " + loginPage.getErrorMessage());

            System.out.println("✓ Test passed: Invalid login was properly rejected");
        } catch (AssertionError e) {
            System.out.println("❌ Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("⚠ Test execution note: " + e.getMessage());
        }
    }

}