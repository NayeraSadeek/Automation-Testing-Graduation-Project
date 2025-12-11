package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTestSuite extends BaseClass {

    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    private GuestCheckoutPage guestCheckoutPage;
    private LoggedInCheckoutPage loggedInCheckoutPage;
    private ShippingPage shippingPage;
    private PaymentPage paymentPage;
    private OrderConfirmationPage orderConfirmationPage;

    public CheckoutTestSuite() {
        super();
    }

    @BeforeMethod
    public void setupTest() {
        System.out.println("\n=== Starting new test ===");


    }

    @AfterMethod
    public void cleanupTest() {
        try {
            if (driver != null && isDriverAlive()) {
                driver.manage().deleteAllCookies();
                System.out.println("✓ Cookies cleared");
            }
        } catch (Exception e) {
            System.out.println("⚠ Could not clear cookies: " + e.getMessage());
        }
    }

    // ==================== GUEST CHECKOUT TESTS ====================

    @Test(priority = 1, description = "Test Guest Checkout - Navigate to Checkout Page")
    public void testGuestCheckoutNavigate() {
        try {
            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            Assert.assertTrue(checkoutPage.isOnCheckoutPage(),
                    "❌ Failed: Not on checkout page");
            System.out.println("✓ Test passed: Successfully navigated to checkout page");
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 2, description = "Test Guest Checkout - Select Guest Option")
    public void testGuestCheckoutSelection() {
        try {
            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            System.out.println("Step 1: Selecting guest checkout option...");
            checkoutPage.selectGuestCheckout();

            System.out.println("Step 2: Verifying guest checkout page loaded...");
            guestCheckoutPage = new GuestCheckoutPage(driver);
            Assert.assertTrue(guestCheckoutPage.isOnGuestBillingStep(),
                    "❌ Failed: Guest billing step not loaded");

            System.out.println("✓ Test passed: Guest checkout option selected successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 3, description = "Test Guest Checkout - Fill Billing Details")
    public void testGuestCheckoutFillDetails() {
        try {
            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectGuestCheckout();

            guestCheckoutPage = new GuestCheckoutPage(driver);

            System.out.println("Step 1: Filling guest billing details...");
            guestCheckoutPage.fillGuestBillingDetails(
                    "John",
                    "Doe",
                    "john.doe@example.com",
                    "123 Main Street",
                    "New York",
                    "10001",
                    "United States",
                    "New York"
            );

            System.out.println("Step 2: Proceeding to next step...");
            guestCheckoutPage.continueToBillingAddress();

            System.out.println("✓ Test passed: Guest billing details filled successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    // ==================== LOGGED-IN CHECKOUT TESTS ====================

    @Test(priority = 4, description = "Test Logged-In Checkout - Login First")
    public void testLoggedInCheckoutLogin() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();

            System.out.println("Step 1: Logging in with test account...");
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            boolean loginSuccess = loginPage.isLoginSuccessful();
            Assert.assertTrue(loginSuccess,
                    "❌ Failed: Login unsuccessful");

            System.out.println("✓ Test passed: Successfully logged in");
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 5, description = "Test Logged-In Checkout - Navigate to Checkout")
    public void testLoggedInCheckoutNavigate() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            Assert.assertTrue(checkoutPage.isOnCheckoutPage(),
                    "❌ Failed: Not on checkout page");
            System.out.println("✓ Test passed: Successfully navigated to checkout as logged-in user");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 6, description = "Test Logged-In Checkout - Select Logged-In Option")
    public void testLoggedInCheckoutSelection() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            System.out.println("Step 1: Selecting logged-in checkout option...");
            checkoutPage.selectLoggedInCheckout();

            System.out.println("Step 2: Verifying logged-in billing step loaded...");
            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            Assert.assertTrue(loggedInCheckoutPage.isOnLoggedInBillingStep(),
                    "❌ Failed: Logged-in billing step not loaded");

            System.out.println("✓ Test passed: Logged-in checkout option selected successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 7, description = "Test Logged-In Checkout - Use Existing Address")
    public void testLoggedInCheckoutUseExistingAddress() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);

            System.out.println("Step 1: Using existing address...");
            loggedInCheckoutPage.useExistingAddress();

            System.out.println("Step 2: Verifying shipping page loaded...");
            shippingPage = new ShippingPage(driver);
            Assert.assertTrue(shippingPage.isOnShippingAddressStep() || shippingPage.isOnShippingMethodStep(),
                    "❌ Failed: Shipping step not loaded");

            System.out.println("✓ Test passed: Successfully used existing address");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 8, description = "Test Logged-In Checkout - Fill New Billing Address")
    public void testLoggedInCheckoutNewAddress() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);

            System.out.println("Step 1: Selecting new address option...");
            loggedInCheckoutPage.useNewBillingAddress();

            System.out.println("Step 2: Filling billing details...");
            loggedInCheckoutPage.fillLoggedInBillingDetails(
                    "Jane",
                    "Smith",
                    "456 Oak Avenue",
                    "Los Angeles",
                    "90001",
                    "United States",
                    "California"
            );

            System.out.println("Step 3: Continuing to shipping...");
            loggedInCheckoutPage.continueToShipping();

            System.out.println("✓ Test passed: New billing address filled and submitted successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    // ==================== SHIPPING TESTS ====================

    @Test(priority = 9, description = "Test Shipping - Verify Shipping Page Loaded")
    public void testShippingPageLoad() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("nyara@outlook.com", "password123");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            Assert.assertTrue(shippingPage.isOnShippingAddressStep() || shippingPage.isOnShippingMethodStep(),
                    "❌ Failed: Shipping page not loaded");

            System.out.println("✓ Test passed: Shipping page loaded successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 10, description = "Test Shipping - Fill New Shipping Address")
    public void testShippingAddressFill() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "password123");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);

            System.out.println("Step 1: Filling shipping address...");
            shippingPage.fillShippingAddress(
                    "Robert",
                    "Johnson",
                    "789 Pine Road",
                    "Chicago",
                    "60601",
                    "United States",
                    "Illinois"
            );

            System.out.println("Step 2: Continuing to shipping method...");
            shippingPage.continueToShippingMethod();

            System.out.println("✓ Test passed: Shipping address filled successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 11, description = "Test Shipping - Select Shipping Method")
    public void testShippingMethodSelection() {
        try {
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("nyara@outlook.com", "password123");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.fillShippingAddress("Robert", "Johnson", "789 Pine Road",
                    "Chicago", "60601", "United States", "Illinois");
            shippingPage.continueToShippingMethod();

            System.out.println("Step 1: Selecting shipping method...");
            shippingPage.selectShippingMethod();

            System.out.println("Step 2: Continuing to payment...");
            shippingPage.continueToPayment();

            System.out.println("✓ Test passed: Shipping method selected successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    // ==================== PAYMENT TESTS ====================

    @Test(priority = 12, description = "Test Payment - Verify Payment Page Loaded")
    public void testPaymentPageLoad() {
        try {
            // Complete full flow to reach payment page
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("nyara@outlook.com", "password123");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();

            if (!checkoutPage.isOnCheckoutPage()) {
                throw new SkipException("Cannot reach checkout page");
            }

            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.selectShippingMethod();
            shippingPage.continueToPayment();

            paymentPage = new PaymentPage(driver);
            Assert.assertTrue(paymentPage.isOnPaymentPage(),
                    "❌ Failed: Payment page not loaded");

            System.out.println("✓ Test passed: Payment page loaded successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 13, description = "Test Payment - Select Payment Method")
    public void testPaymentMethodSelection() {
        try {
            // Complete full flow
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();
            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.selectShippingMethod();
            shippingPage.continueToPayment();

            paymentPage = new PaymentPage(driver);

            System.out.println("Step 1: Selecting payment method...");
            paymentPage.selectPaymentMethod();

            System.out.println("Step 2: Continuing to order review...");
            paymentPage.continueToOrderReview();

            System.out.println("✓ Test passed: Payment method selected successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 14, description = "Test Payment - Confirm Order")
    public void testOrderConfirmation() {
        try {
            // Complete full flow
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();
            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.selectShippingMethod();
            shippingPage.continueToPayment();

            paymentPage = new PaymentPage(driver);
            paymentPage.selectPaymentMethod();

            System.out.println("Step 1: Confirming order...");
            paymentPage.confirmOrder();

            System.out.println("Step 2: Verifying order confirmation page...");
            orderConfirmationPage = new OrderConfirmationPage(driver);

            Assert.assertTrue(orderConfirmationPage.isOnConfirmationPage(),
                    "❌ Failed: Not on order confirmation page");

            System.out.println("✓ Test passed: Order confirmed successfully");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    // ==================== ORDER CONFIRMATION TESTS ====================

    @Test(priority = 15, description = "Test Order Confirmation - Verify Order Number")
    public void testOrderNumberDisplay() {
        try {
            // Complete full checkout flow first
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();
            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.selectShippingMethod();
            shippingPage.continueToPayment();

            paymentPage = new PaymentPage(driver);
            paymentPage.selectPaymentMethod();
            paymentPage.confirmOrder();

            orderConfirmationPage = new OrderConfirmationPage(driver);
            String orderNumber = orderConfirmationPage.getOrderNumber();

            Assert.assertNotNull(orderNumber, "❌ Failed: Order number is null");
            Assert.assertFalse(orderNumber.isEmpty(), "❌ Failed: Order number is empty");

            System.out.println("✓ Test passed: Order number displayed: " + orderNumber);
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 16, description = "Test Order Confirmation - Verify Confirmation Message")
    public void testConfirmationMessage() {
        try {
            // Complete full checkout flow first
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();
            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.selectShippingMethod();
            shippingPage.continueToPayment();

            paymentPage = new PaymentPage(driver);
            paymentPage.selectPaymentMethod();
            paymentPage.confirmOrder();

            orderConfirmationPage = new OrderConfirmationPage(driver);
            String confirmationMsg = orderConfirmationPage.getConfirmationMessage();

            Assert.assertNotNull(confirmationMsg, "❌ Failed: Confirmation message is null");
            Assert.assertTrue(confirmationMsg.toLowerCase().contains("order") ||
                            confirmationMsg.toLowerCase().contains("placed") ||
                            confirmationMsg.toLowerCase().contains("success"),
                    "❌ Failed: Confirmation message does not contain expected text");

            System.out.println("✓ Test passed: Confirmation message: " + confirmationMsg);
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 17, description = "Test Order Confirmation - Verify Order Details Display")
    public void testOrderDetailsDisplay() {
        try {
            // Complete full checkout flow first
            loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            loginPage.loginWithCredentials("ny1@outlook.com", "12345678");

            if (!loginPage.isLoginSuccessful()) {
                throw new SkipException("Login failed - cannot proceed");
            }

            checkoutPage = new CheckoutPage(driver);
            checkoutPage.navigateTo();
            checkoutPage.selectLoggedInCheckout();

            loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
            loggedInCheckoutPage.useExistingAddress();

            shippingPage = new ShippingPage(driver);
            shippingPage.selectShippingMethod();
            shippingPage.continueToPayment();

            paymentPage = new PaymentPage(driver);
            paymentPage.selectPaymentMethod();
            paymentPage.confirmOrder();

            orderConfirmationPage = new OrderConfirmationPage(driver);

            System.out.println("Step 1: Checking billing address...");
            Assert.assertTrue(orderConfirmationPage.isBillingAddressDisplayed(),
                    "❌ Failed: Billing address not displayed");

            System.out.println("Step 2: Checking shipping address...");
            Assert.assertTrue(orderConfirmationPage.isShippingAddressDisplayed(),
                    "❌ Failed: Shipping address not displayed");

            System.out.println("Step 3: Checking shipping method...");
            Assert.assertTrue(orderConfirmationPage.isShippingMethodDisplayed(),
                    "❌ Failed: Shipping method not displayed");

            System.out.println("Step 4: Checking payment method...");
            Assert.assertTrue(orderConfirmationPage.isPaymentMethodDisplayed(),
                    "❌ Failed: Payment method not displayed");

            System.out.println("✓ Test passed: All order details displayed correctly");
        } catch (SkipException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }
}