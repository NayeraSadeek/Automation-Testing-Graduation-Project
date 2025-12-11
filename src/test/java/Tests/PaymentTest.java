package Tests;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PaymentTest extends BaseClass {

    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    private LoggedInCheckoutPage loggedInCheckoutPage;
    private ShippingPage shippingPage;
    private PaymentPage paymentPage;
    private OrderConfirmationPage orderConfirmationPage;

    private static final String TEST_EMAIL = "nyara@outlook.com";
    private static final String TEST_PASSWORD = "1234567";

    public PaymentTest(WebDriver driver) {
        super(driver);
    }

    @BeforeMethod
    public void initializePages() {
        // Page objects are initialized with the driver from BaseClass
        loginPage = new LoginPage(driver);
        checkoutPage = new CheckoutPage(driver);
        loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
        paymentPage = new PaymentPage(driver);
        orderConfirmationPage = new OrderConfirmationPage(driver);
    }

    @Test(priority = 1, description = "Login before payment tests")
    public void testUserLogin() {
        loginPage.navigateTo();
        loginPage.loginWithCredentials(TEST_EMAIL, TEST_PASSWORD);

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful");
        System.out.println("✓ User logged in successfully");
    }

    @Test(priority = 2, dependsOnMethods = "testUserLogin",
            description = "Verify payment page loads after shipping")
    public void testPaymentPageLoads() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        Assert.assertTrue(paymentPage.isOnPaymentPage(),
                "Should be on payment page");
        System.out.println("✓ Payment page loaded successfully");
    }

    @Test(priority = 3, dependsOnMethods = "testUserLogin",
            description = "Test payment method selection")
    public void testPaymentMethodSelection() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        System.out.println("✓ Payment method selected successfully");
    }

    @Test(priority = 4, dependsOnMethods = "testUserLogin",
            description = "Test payment page transition to order review")
    public void testPaymentToOrderReviewTransition() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();

        System.out.println("✓ Successfully transitioned to order review");
    }

    @Test(priority = 5, dependsOnMethods = "testUserLogin",
            description = "Test agreeing to terms and conditions")
    public void testAgreeToTermsAndConditions() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.agreeToTermsAndConditions();

        System.out.println("✓ Terms and conditions agreed successfully");
    }

    @Test(priority = 6, dependsOnMethods = "testUserLogin",
            description = "Test order confirmation button click")
    public void testConfirmOrderButton() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
        System.out.println("✓ Order confirmation button clicked successfully");
    }

    @Test(priority = 7, dependsOnMethods = "testUserLogin",
            description = "Test payment with different billing address")
    public void testPaymentWithDifferentBillingAddress() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useNewBillingAddress();
        loggedInCheckoutPage.fillLoggedInBillingDetails(
                "Robert",
                "Anderson",
                "999 Birch Street",
                "Phoenix",
                "85001",
                "United States",
                "Arizona"
        );
        loggedInCheckoutPage.continueToShipping();

        shippingPage.useExistingShippingAddress();
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order with different billing address should be confirmed");
//        Assert.assertTrue(orderConfirmationPage.isBillingAddressDisplayed(),
//                "Billing address should be displayed on confirmation");
        System.out.println("✓ Payment with different billing address completed");
    }

    @Test(priority = 8, dependsOnMethods = "testUserLogin",
            description = "Complete payment process with all details")
    public void testCompletePaymentProcess() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useNewBillingAddress();
        loggedInCheckoutPage.fillLoggedInBillingDetails(
                "Elizabeth",
                "Thomas",
                "246 Walnut Court",
                "Philadelphia",
                "19103",
                "United States",
                "Pennsylvania"
        );
        loggedInCheckoutPage.continueToShipping();

        shippingPage.fillShippingAddress(
                "Elizabeth",
                "Thomas",
                "357 Spruce Avenue",
                "Philadelphia",
                "19104",
                "United States",
                "Pennsylvania"
        );
        shippingPage.continueToShippingMethod();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        Assert.assertTrue(paymentPage.isOnPaymentPage(),
                "Should be on payment page");

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.agreeToTermsAndConditions();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
//        Assert.assertTrue(orderConfirmationPage.isPaymentMethodDisplayed(),
//                "Payment method should be displayed on confirmation");
        System.out.println("✓ Complete payment process verified successfully");
    }
}