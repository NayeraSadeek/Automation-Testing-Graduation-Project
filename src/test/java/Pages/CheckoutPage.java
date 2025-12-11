package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BaseClass {

    protected WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        super();
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//input[@name='checkout_option' and @value='guest']")
    private WebElement guestCheckoutRadio;

    @FindBy(xpath = "//input[@name='checkout_option' and @value='register']")
    private WebElement loggedInCheckoutRadio;

    @FindBy(id = "button-account")
    private WebElement continueAccountButton;


    // Navigate only
    public void navigateTo() {
        String checkoutUrl = "http://localhost/opencart/index.php?route=checkout/checkout";
        navigateTo(checkoutUrl);
        System.out.println("✓ Navigated to Checkout page");
    }
    // Select guest checkout
    public void selectGuestCheckout() {
        try {
            waitForElementToBeClickable(guestCheckoutRadio);
            click(guestCheckoutRadio);
            waitForElementToBeClickable(continueAccountButton);
            click(continueAccountButton);
            System.out.println("✓ Guest checkout selected");
        } catch (Exception e) {
            System.out.println("❌ Error selecting guest checkout: " + e.getMessage());
            throw e;
        }
    }

    // Select logged-in checkout
    public void selectLoggedInCheckout() {
        try {
            waitForElementToBeClickable(loggedInCheckoutRadio);
            click(loggedInCheckoutRadio);
            waitForElementToBeClickable(continueAccountButton);
            click(continueAccountButton);
            System.out.println("✓ Logged-in checkout selected");
        } catch (Exception e) {
            System.out.println("❌ Error selecting logged-in checkout: " + e.getMessage());
            throw e;
        }
    }

    // For logged-in user, nothing else is needed
    public boolean isOnCheckoutPage() {
        try {
            return getCurrentUrl().contains("checkout/checkout");
        } catch (Exception e) {
            System.out.println("⚠ Error checking checkout page: " + e.getMessage());
            return false;
        }
    }

}
