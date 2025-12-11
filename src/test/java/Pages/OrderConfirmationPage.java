package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderConfirmationPage extends BaseClass {
    protected WebDriver driver;

    // Order Confirmation Elements
    @FindBy(xpath = "//h1[contains(text(), 'Your order has been placed')]")
    private WebElement confirmationHeading;

    @FindBy(xpath = "//div[@class='alert alert-success']")
    private WebElement successMessage;

    // Order Number
    @FindBy(xpath = "//p[contains(text(), 'Your order number is')]")
    private WebElement orderNumberElement;

    // Buttons
    @FindBy(xpath = "//a[contains(@href,'account') and contains(@class,'btn')]")
    private WebElement continueShopping;

    @FindBy(xpath = "//a[contains(@href,'order') and contains(@class,'btn')]")
    private WebElement viewOrdersButton;

    public OrderConfirmationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isOrderConfirmed() {
        try {
            waitForElement(confirmationHeading);
            return isElementDisplayed(confirmationHeading);
        } catch (Exception e) {
            return isElementDisplayed(successMessage);
        }
    }

    public String getOrderNumber() {
        try {
            String orderText = getText(orderNumberElement);
            return orderText.replaceAll("[^0-9]", "");
        } catch (Exception e) {
            System.out.println("⚠ Could not retrieve order number: " + e.getMessage());
            return "";
        }
    }

    public String getConfirmationMessage() {
        try {
            return getText(confirmationHeading);
        } catch (Exception e) {
            return getText(successMessage);
        }
    }

    public String getBillingAddressText() {
        try {
            WebElement addressContent = driver.findElement(
                    By.xpath("//b[contains(text(),'Billing Address')]/parent::p")
            );
            return addressContent.getText().replace("Billing Address", "").trim();
        } catch (Exception e) {
            System.out.println("⚠ Could not retrieve billing address: " + e.getMessage());
            return "";
        }
    }

    public String getShippingAddressText() {
        try {
            WebElement addressContent = driver.findElement(
                    By.xpath("//b[contains(text(),'Shipping Address')]/parent::p")
            );
            return addressContent.getText().replace("Shipping Address", "").trim();
        } catch (Exception e) {
            System.out.println("⚠ Could not retrieve shipping address: " + e.getMessage());
            return "";
        }
    }

    public void clickContinueShopping() {
        try {
            waitForElementToBeClickable(continueShopping);
            click(continueShopping);
            System.out.println("✓ Continuing shopping");
        } catch (Exception e) {
            System.out.println("❌ Could not click Continue Shopping: " + e.getMessage());
        }
    }

    public void viewOrders() {
        try {
            waitForElementToBeClickable(viewOrdersButton);
            click(viewOrdersButton);
            System.out.println("✓ Viewing orders");
        } catch (Exception e) {
            System.out.println("❌ Could not click View Orders: " + e.getMessage());
        }
    }

    public boolean isOnConfirmationPage() {
        return getCurrentUrl().contains("success") || isOrderConfirmed();
    }
}
