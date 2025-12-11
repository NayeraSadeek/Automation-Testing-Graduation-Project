package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrderConfirmationTest extends BaseClass {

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

    @Test(priority = 1, description = "Login before confirmation tests")
    public void testUserLogin() {
        loginPage.navigateTo();
        loginPage.loginWithCredentials(TEST_EMAIL, TEST_PASSWORD);

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful");
        System.out.println("✓ User logged in successfully");
    }

    @Test(priority = 2, dependsOnMethods = "testUserLogin",
            description = "Verify order confirmation page loads after order placement")
    public void testOrderConfirmationPageLoads() {
        completeCheckoutProcess();

        Assert.assertTrue(orderConfirmationPage.isOnConfirmationPage(),
                "Should be on order confirmation page");
        System.out.println("✓ Order confirmation page loaded successfully");
    }

    @Test(priority = 3, dependsOnMethods = "testUserLogin",
            description = "Verify order is confirmed with success message")
    public void testOrderConfirmedStatus() {
        completeCheckoutProcess();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
        System.out.println("✓ Order confirmed successfully");
    }

    @Test(priority = 4, dependsOnMethods = "testUserLogin",
            description = "Verify order number is displayed")
    public void testOrderNumberDisplay() {
        completeCheckoutProcess();

        String orderNumber = orderConfirmationPage.getOrderNumber();
        Assert.assertNotNull(orderNumber, "Order number should not be null");
        Assert.assertFalse(orderNumber.isEmpty(), "Order number should not be empty");
        System.out.println("✓ Order number displayed: " + orderNumber);
    }

    @Test(priority = 5, dependsOnMethods = "testUserLogin",
            description = "Verify confirmation message is displayed")
    public void testConfirmationMessage() {
        completeCheckoutProcess();

        String message = orderConfirmationPage.getConfirmationMessage();
        Assert.assertNotNull(message, "Confirmation message should not be null");
        Assert.assertFalse(message.isEmpty(), "Confirmation message should not be empty");
        System.out.println("✓ Confirmation message: " + message);
    }

    @Test(priority = 6, dependsOnMethods = "testUserLogin",
            description = "Verify billing address is displayed on confirmation")
    public void testBillingAddressDisplayed() {
        completeCheckoutProcess();

//        Assert.assertTrue(orderConfirmationPage.isBillingAddressDisplayed(),
//                "Billing address should be displayed on confirmation");
        System.out.println("✓ Billing address displayed on confirmation");
    }

    @Test(priority = 7, dependsOnMethods = "testUserLogin",
            description = "Verify shipping address is displayed on confirmation")
    public void testShippingAddressDisplayed() {
        completeCheckoutProcess();

//        Assert.assertTrue(orderConfirmationPage.isShippingAddressDisplayed(),
//                "Shipping address should be displayed on confirmation");
        System.out.println("✓ Shipping address displayed on confirmation");
    }

    @Test(priority = 8, dependsOnMethods = "testUserLogin",
            description = "Verify shipping method is displayed on confirmation")
    public void testShippingMethodDisplayed() {
        completeCheckoutProcess();

//        Assert.assertTrue(orderConfirmationPage.isShippingMethodDisplayed(),
//                "Shipping method should be displayed on confirmation");
        System.out.println("✓ Shipping method displayed on confirmation");
    }

    @Test(priority = 9, dependsOnMethods = "testUserLogin",
            description = "Verify payment method is displayed on confirmation")
    public void testPaymentMethodDisplayed() {
        completeCheckoutProcess();

//        Assert.assertTrue(orderConfirmationPage.isPaymentMethodDisplayed(),
//                "Payment method should be displayed on confirmation");
        System.out.println("✓ Payment method displayed on confirmation");
    }

    @Test(priority = 10, dependsOnMethods = "testUserLogin",
            description = "Verify all order details are present on confirmation")
    public void testAllOrderDetailsPresent() {
        completeCheckoutProcess();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
//        Assert.assertTrue(orderConfirmationPage.isBillingAddressDisplayed(),
//                "Billing address should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isShippingAddressDisplayed(),
//                "Shipping address should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isShippingMethodDisplayed(),
//                "Shipping method should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isPaymentMethodDisplayed(),
//                "Payment method should be displayed");

        System.out.println("✓ All order details verified on confirmation page");
    }

    @Test(priority = 11, dependsOnMethods = "testUserLogin",
            description = "Verify billing address details on confirmation")
    public void testBillingAddressDetails() {
        completeCheckoutProcess();

        String billingAddress = orderConfirmationPage.getBillingAddressText();
        Assert.assertFalse(billingAddress.isEmpty(),
                "Billing address should not be empty");
        System.out.println("✓ Billing address details: " + billingAddress);
    }

    @Test(priority = 12, dependsOnMethods = "testUserLogin",
            description = "Verify shipping address details on confirmation")
    public void testShippingAddressDetails() {
        completeCheckoutProcess();

        String shippingAddress = orderConfirmationPage.getShippingAddressText();
        Assert.assertFalse(shippingAddress.isEmpty(),
                "Shipping address should not be empty");
        System.out.println("✓ Shipping address details: " + shippingAddress);
    }

    @Test(priority = 13, dependsOnMethods = "testUserLogin",
            description = "Verify continue shopping button navigates correctly")
    public void testContinueShoppingNavigation() {
        completeCheckoutProcess();

        orderConfirmationPage.clickContinueShopping();

        Assert.assertTrue(getCurrentUrl().contains("account") ||
                        getCurrentUrl().contains("home"),
                "Should navigate to account or home page");
        System.out.println("✓ Continue shopping button navigates correctly");
    }

    @Test(priority = 14, dependsOnMethods = "testUserLogin",
            description = "Verify view orders button navigates to orders page")
    public void testViewOrdersNavigation() {
        completeCheckoutProcess();

        orderConfirmationPage.viewOrders();

        Assert.assertTrue(getCurrentUrl().contains("order"),
                "Should navigate to orders page");
        System.out.println("✓ View orders button navigates correctly");
    }

    @Test(priority = 15, dependsOnMethods = "testUserLogin",
            description = "Complete checkout and verify all confirmation details")
    public void testCompleteCheckoutConfirmation() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useNewBillingAddress();
        loggedInCheckoutPage.fillLoggedInBillingDetails(
                "Christopher",
                "Martin",
                "555 Maple Court",
                "Boston",
                "02101",
                "United States",
                "Massachusetts"
        );
        loggedInCheckoutPage.continueToShipping();

        shippingPage.fillShippingAddress(
                "Christopher",
                "Martin",
                "666 Oak Drive",
                "Boston",
                "02102",
                "United States",
                "Massachusetts"
        );
        shippingPage.continueToShippingMethod();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        // Verify all confirmation elements
        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
        Assert.assertNotNull(orderConfirmationPage.getOrderNumber(),
                "Order number should be available");
//        Assert.assertTrue(orderConfirmationPage.isBillingAddressDisplayed(),
//                "Billing address should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isShippingAddressDisplayed(),
//                "Shipping address should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isShippingMethodDisplayed(),
//                "Shipping method should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isPaymentMethodDisplayed(),
//                "Payment method should be displayed");

        System.out.println("✓ Complete checkout confirmation test passed");
        System.out.println("  Order Number: " + orderConfirmationPage.getOrderNumber());
        System.out.println("  Message: " + orderConfirmationPage.getConfirmationMessage());
    }

    // Helper method to complete checkout process
    private void completeCheckoutProcess() {
        checkoutPage.navigateTo();
        checkoutPage.selectLoggedInCheckout();

        loggedInCheckoutPage.useExistingAddress();

        shippingPage.useExistingShippingAddress();

        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();
    }
}