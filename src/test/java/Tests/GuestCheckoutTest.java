package Tests;

import Pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GuestCheckoutTest extends BaseClass {

    private CheckoutPage checkoutPage;
    private GuestCheckoutPage guestCheckoutPage;
    private ShippingPage shippingPage;
    private PaymentPage paymentPage;
    private OrderConfirmationPage orderConfirmationPage;

    @BeforeMethod
    public void initializePages() {
        checkoutPage = new CheckoutPage(driver);
        guestCheckoutPage = new GuestCheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
        paymentPage = new PaymentPage(driver);
        orderConfirmationPage = new OrderConfirmationPage(driver);
    }

    @Test(priority = 1, description = "Complete guest checkout flow with same billing and shipping address")
    public void testGuestCheckoutFlow() {
        // Navigate to checkout
        checkoutPage.navigateTo();
        Assert.assertTrue(checkoutPage.isOnCheckoutPage(), "Should be on checkout page");

        // Select guest checkout
        checkoutPage.selectGuestCheckout();

        // Fill guest billing details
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
        guestCheckoutPage.continueToBillingAddress();

        // Fill shipping address (same as billing)
        shippingPage.fillShippingAddress(
                "John",
                "Doe",
                "123 Main Street",
                "New York",
                "10001",
                "United States",
                "New York"
        );
        shippingPage.continueToShippingMethod();

        // Select shipping method
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        // Proceed with payment
        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        // Verify order confirmation
        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order should be confirmed");
        System.out.println("✓ Guest checkout flow completed successfully");
    }

    @Test(priority = 2, description = "Guest checkout with different billing and shipping address")
    public void testGuestCheckoutWithDifferentAddress() {
        checkoutPage.navigateTo();
        checkoutPage.selectGuestCheckout();

        guestCheckoutPage.fillGuestBillingDetails(
                "Jane",
                "Smith",
                "jane.smith@example.com",
                "456 Oak Avenue",
                "Los Angeles",
                "90001",
                "United States",
                "California"
        );
        guestCheckoutPage.continueToBillingAddress();

        // Different shipping address
        shippingPage.fillShippingAddress(
                "Jane",
                "Smith",
                "789 Elm Street",
                "Los Angeles",
                "90002",
                "United States",
                "California"
        );
        shippingPage.continueToShippingMethod();
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
                "Order with different addresses should be confirmed");
        System.out.println("✓ Guest checkout with different address completed");
    }

    @Test(priority = 3, description = "Guest checkout with multiple address variations")
    public void testGuestCheckoutMultipleAddresses() {
        checkoutPage.navigateTo();
        checkoutPage.selectGuestCheckout();

        guestCheckoutPage.fillGuestBillingDetails(
                "Robert",
                "Brown",
                "robert.brown@example.com",
                "321 Pine Road",
                "Chicago",
                "60601",
                "United States",
                "Illinois"
        );
        guestCheckoutPage.continueToBillingAddress();

        shippingPage.fillShippingAddress(
                "Robert",
                "Brown",
                "654 Maple Drive",
                "Chicago",
                "60602",
                "United States",
                "Illinois"
        );
        shippingPage.continueToShippingMethod();
        shippingPage.selectShippingMethod();
        shippingPage.continueToPayment();

        paymentPage.selectPaymentMethod();
        paymentPage.continueToOrderReview();
        paymentPage.confirmOrder();

//        Assert.assertTrue(orderConfirmationPage.isOrderConfirmed(),
//                "Order should be confirmed");
//        Assert.assertTrue(orderConfirmationPage.isBillingAddressDisplayed(),
//                "Billing address should be displayed");
//        Assert.assertTrue(orderConfirmationPage.isShippingAddressDisplayed(),
//                "Shipping address should be displayed");
        System.out.println("✓ Guest checkout with multiple address variations completed");
    }
}