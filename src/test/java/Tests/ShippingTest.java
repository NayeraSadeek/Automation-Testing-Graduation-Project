package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShippingTest extends BaseClass {

    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    private LoggedInCheckoutPage loggedInCheckoutPage;
    private ShippingPage shippingPage;
    private PaymentPage paymentPage;
    private OrderConfirmationPage orderConfirmationPage;

    private static final String TEST_EMAIL = "nyara@outlook.com";
    private static final String TEST_PASSWORD = "1234567";

    @BeforeMethod
    public void initializePages() {
        loginPage = new LoginPage(driver);
        checkoutPage = new CheckoutPage(driver);
        loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
        paymentPage = new PaymentPage(driver);
        orderConfirmationPage = new OrderConfirmationPage(driver);
    }

    @Test(priority = 1, description = "Login before shipping tests")
    public void testUserLogin() {
        loginPage.navigateTo();
        loginPage.loginWithCredentials(TEST_EMAIL, TEST_PASSWORD);

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful");
        System.out.println("✓ User logged in successfully");
    }

    @Test(priority = 2, dependsOnMethods = "testUserLogin",
            description = "Verify shipping page loads after billing details")
    public void testShippingPageLoads() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();

        Assert.assertTrue(shippingPage.isOnShippingAddressStep(),
                "Should be on shipping address step");
        System.out.println("✓ Shipping page loaded successfully");
    }

    @Test(priority = 3, dependsOnMethods = "testUserLogin",
            description = "Test using existing shipping address")
    public void testUseExistingShippingAddress() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        Assert.assertTrue(shippingPage.isOnShippingMethodStep(),
                "Should proceed to shipping method step");
        System.out.println("✓ Existing shipping address used successfully");
    }

    @Test(priority = 4, dependsOnMethods = "testUserLogin",
            description = "Test filling new shipping address")
    public void testFillNewShippingAddress() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();

        shippingPage.fillShippingAddress(
                "Emma",
                "Taylor",
                "456 Oak Avenue",
                "San Francisco",
                "94102",
                "United States",
                "California"
        );
        shippingPage.continueToShippingMethod();

        Assert.assertTrue(shippingPage.isOnShippingMethodStep(),
                "Should proceed to shipping method step");
        System.out.println("✓ New shipping address filled successfully");
    }

    @Test(priority = 5, dependsOnMethods = "testUserLogin",
            description = "Test shipping method selection")
    public void testSelectShippingMethod() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        System.out.println("✓ Shipping method selected successfully");
    }

    @Test(priority = 6, dependsOnMethods = "testUserLogin",
            description = "Complete checkout through shipping to payment")
    public void testShippingToPaymentTransition() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        Assert.assertTrue(paymentPage.isOnPaymentPage(),
                "Should proceed to payment page");
        System.out.println("✓ Successfully transitioned to payment page");
    }

    @Test(priority = 7, dependsOnMethods = "testUserLogin",
            description = "Test shipping with different cities")
    public void testShippingToDifferentCities() {
        String[] cities = {"New York", "Los Angeles", "Chicago", "Houston"};
        String[] states = {"New York", "California", "Illinois", "Texas"};

        for (int i = 0; i < cities.length; i++) {
            checkoutPage.navigateTo();
            checkoutPage.selectLoggedInCheckout();
            loggedInCheckoutPage.useExistingAddress();

            shippingPage.fillShippingAddress(
                    "Test",
                    "User",
                    "123 Main Street",
                    cities[i],
                    "10001",
                    "United States",
                    states[i]
            );
            shippingPage.continueToShippingMethod();

            Assert.assertTrue(shippingPage.isOnShippingMethodStep(),
                    "Should reach shipping method for " + cities[i]);
            System.out.println("✓ Shipping to " + cities[i] + " verified");

            // Navigate back for next iteration
            driver.navigate().back();
        }
    }

    @Test(priority = 8, dependsOnMethods = "testUserLogin",
            description = "Complete full checkout with shipping verification")
    public void testCompleteCheckoutWithShipping() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();
        Assert.assertTrue(shippingPage.isOnShippingAddressStep(),
                "Should be on shipping step");

        shippingPage.fillShippingAddress(
                "Michael",
                "Johnson",
                "789 Elm Street",
                "Los Angeles",
                "90001",
                "United States",
                "California"
        );
        shippingPage.continueToShippingMethod();
        Assert.assertTrue(shippingPage.isOnShippingMethodStep(),
                "Should be on shipping method selection");

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
//        Assert.assertTrue(orderConfirmationPage.isShippingMethodDisplayed(),
//                "Shipping method should be displayed on confirmation");
        System.out.println("✓ Complete checkout with shipping verification passed");
    }
}