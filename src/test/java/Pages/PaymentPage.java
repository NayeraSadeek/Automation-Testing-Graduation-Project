package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage extends BaseClass {
    protected WebDriver driver;

    // Payment Method Selection
    @FindBy(xpath = "//input[@name='payment_method']")
    private WebElement paymentMethodRadio;

    @FindBy(id = "button-payment-method")
    private WebElement continuePaymentMethodButton;

    // Payment Address Fields
    @FindBy(id = "input-payment-firstname")
    private WebElement paymentFirstNameField;

    @FindBy(id = "input-payment-lastname")
    private WebElement paymentLastNameField;

    @FindBy(id = "input-payment-company")
    private WebElement paymentCompanyField;

    @FindBy(id = "input-payment-address-1")
    private WebElement paymentAddressField;

    @FindBy(id = "input-payment-city")
    private WebElement paymentCityField;

    @FindBy(id = "input-payment-postcode")
    private WebElement paymentPostcodeField;

    @FindBy(id = "input-payment-country")
    private WebElement paymentCountryDropdown;

    @FindBy(id = "input-payment-zone")
    private WebElement paymentStateDropdown;

    // Terms and Conditions
    @FindBy(xpath = "//input[@name='agree']")
    private WebElement agreeTermsCheckbox;

    // Order Placement Button
    @FindBy(id = "button-confirm")
    private WebElement confirmOrderButton;

    public PaymentPage(WebDriver driver) {
        super();
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectPaymentMethod() {
        try {
            waitForElement(paymentMethodRadio);
            waitForElementToBeClickable(paymentMethodRadio);
            click(paymentMethodRadio);
            System.out.println("✓ Payment method selected");
        } catch (Exception e) {
            System.out.println("❌ Error selecting payment method: " + e.getMessage());
            throw e;
        }
    }

    public void continueToOrderReview() {
        try {
            waitForElementToBeClickable(continuePaymentMethodButton);
            click(continuePaymentMethodButton);
            System.out.println("✓ Proceeding to order review");
        } catch (Exception e) {
            System.out.println("❌ Error continuing to order review: " + e.getMessage());
            throw e;
        }
    }

    public void fillPaymentBillingDetails(
            String firstName,
            String lastName,
            String address,
            String city,
            String postcode,
            String country,
            String state) {

        try {
            waitForElement(paymentFirstNameField);
            sendKeys(paymentFirstNameField, firstName);
            sendKeys(paymentLastNameField, lastName);
            sendKeys(paymentAddressField, address);
            sendKeys(paymentCityField, city);
            sendKeys(paymentPostcodeField, postcode);

            waitForElement(paymentCountryDropdown);
            selectDropdownByText(paymentCountryDropdown, country);

            waitForElement(paymentStateDropdown);
            selectDropdownByText(paymentStateDropdown, state);

            System.out.println("✓ Payment billing details filled");
        } catch (Exception e) {
            System.out.println("⚠ Payment fields not available (might be auto-filled): " + e.getMessage());
        }
    }

    public void agreeToTermsAndConditions() {
        try {
            waitForElement(agreeTermsCheckbox);
            if (!agreeTermsCheckbox.isSelected()) {
                click(agreeTermsCheckbox);
            }
            System.out.println("✓ Terms and conditions agreed");
        } catch (Exception e) {
            System.out.println("⚠ Terms checkbox not found: " + e.getMessage());
        }
    }

    public void confirmOrder() {
        try {
            agreeToTermsAndConditions();
            waitForElementToBeClickable(confirmOrderButton);
            click(confirmOrderButton);
            System.out.println("✓ Order confirmed");
        } catch (Exception e) {
            System.out.println("❌ Error confirming order: " + e.getMessage());
            throw e;
        }
    }

    public boolean isOnPaymentMethodStep() {
        try {
            return isElementDisplayed(paymentMethodRadio);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnPaymentPage() {
        try {
            return getCurrentUrl().contains("payment");
        } catch (Exception e) {
            return false;
        }
    }
}