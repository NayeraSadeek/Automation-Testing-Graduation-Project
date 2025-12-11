package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoggedInCheckoutTest extends BaseClass {

    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    private LoggedInCheckoutPage loggedInCheckoutPage;
    private ShippingPage shippingPage;
    private PaymentPage paymentPage;
    private OrderConfirmationPage orderConfirmationPage;

    private static final String TEST_EMAIL = "ny1@outlook.com";
    private static final String TEST_PASSWORD = "12345678";

    @BeforeMethod
    public void initializePages() {
        loginPage = new LoginPage(driver);
        checkoutPage = new CheckoutPage(driver);
        loggedInCheckoutPage = new LoggedInCheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
        paymentPage = new PaymentPage(driver);
        orderConfirmationPage = new OrderConfirmationPage(driver);
    }

    @Test(priority = 1, description = "User login with valid credentials")
    public void testUserLogin() {
        loginPage.navigateTo();
        loginPage.loginWithCredentials(TEST_EMAIL, TEST_PASSWORD);

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful");
        System.out.println("✓ User logged in successfully");
    }

    @Test(priority = 2, dependsOnMethods = "testUserLogin",
            description = "Logged-in checkout with existing address")
    public void testLoggedInCheckoutWithExistingAddress() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        // Use existing address
        loggedInCheckoutPage.useExistingAddress();

        // Proceed to shipping
        shippingPage.useExistingShippingAddress();

        // Select shipping method
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        // Complete payment
        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order with existing address should be confirmed");
        System.out.println("✓ Logged-in checkout with existing address completed");
    }

    @Test(priority = 3, dependsOnMethods = "testUserLogin",
            description = "Logged-in checkout with new billing address and existing shipping")
    public void testLoggedInCheckoutWithNewBillingAddress() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        // Use new billing address
        loggedInCheckoutPage.useNewBillingAddress();
        loggedInCheckoutPage.fillLoggedInBillingDetails(
                "nayera",
                "Sadeek",
                "HOME",
                "Qena",
                "11111",
                " Egypt",
                "Asyut"
        );
        loggedInCheckoutPage.continueToShipping();

        // Use existing shipping address
        shippingPage.useExistingShippingAddress();

        // Select shipping method
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        // Complete payment
        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order with new billing address should be confirmed");
        System.out.println("✓ Logged-in checkout with new billing address completed");
    }

    @Test(priority = 4, dependsOnMethods = "testUserLogin",
            description = "Logged-in checkout with new billing and new shipping addresses")
    public void testLoggedInCheckoutWithNewAddresses() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        // Use new billing address
        loggedInCheckoutPage.useNewBillingAddress();
        loggedInCheckoutPage.fillLoggedInBillingDetails(
                "Sarah",
                "Williams",
                "321 Pine Road",
                "Chicago",
                "60601",
                "United States",
                "Illinois"
        );
        loggedInCheckoutPage.continueToShipping();

        // Use new shipping address
        shippingPage.fillShippingAddress(
                "Sarah",
                "Williams",
                "654 Maple Drive",
                "Chicago",
                "60602",
                "United States",
                "Illinois"
        );
        shippingPage.continueToShippingMethod();

        // Select shipping method
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        // Complete payment
        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order with new addresses should be confirmed");
        System.out.println("✓ Logged-in checkout with new addresses completed");
    }

    @Test(priority = 5, dependsOnMethods = "testUserLogin",
            description = "Logged-in checkout with existing billing and new shipping address")
    public void testLoggedInCheckoutWithExistingBillingNewShipping() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        // Use existing billing address
        loggedInCheckoutPage.useExistingAddress();

        // Use new shipping address
        shippingPage.fillShippingAddress(
                "David",
                "Miller",
                "987 Cedar Lane",
                "Houston",
                "77001",
                "United States",
                "Texas"
        );
        shippingPage.continueToShippingMethod();

        // Select shipping method
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        // Complete payment
        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order with existing billing and new shipping should be confirmed");
        System.out.println("✓ Logged-in checkout with existing billing and new shipping completed");
    }
}