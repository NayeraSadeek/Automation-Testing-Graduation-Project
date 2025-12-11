package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShippingPage extends BaseClass {
    protected WebDriver driver;

    // Shipping Address Elements
    @FindBy(xpath = "//input[@name='shipping_address'][@value='existing']")
    private WebElement useExistingShippingAddressRadio;

    @FindBy(xpath = "//input[@name='shipping_address'][@value='new']")
    private WebElement useNewShippingAddressRadio;

    @FindBy(id = "input-shipping-firstname")
    private WebElement shippingFirstNameField;

    @FindBy(id = "input-shipping-lastname")
    private WebElement shippingLastNameField;

    @FindBy(id = "input-shipping-address-1")
    private WebElement shippingAddressField;

    @FindBy(id = "input-shipping-city")
    private WebElement shippingCityField;

    @FindBy(id = "input-shipping-postcode")
    private WebElement shippingPostcodeField;

    @FindBy(id = "input-shipping-country")
    private WebElement shippingCountryDropdown;

    @FindBy(id = "input-shipping-zone")
    private WebElement shippingStateDropdown;

    @FindBy(id = "button-shipping-address")
    private WebElement continueShippingButton;

    // Shipping Method Selection
    @FindBy(xpath = "//input[@name='shipping_method']")
    private WebElement shippingMethodRadio;

    @FindBy(id = "button-shipping-method")
    private WebElement continueShippingMethodButton;

    public ShippingPage(WebDriver driver) {
        super();
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void useExistingShippingAddress() {
        try {
            waitForElementToBeClickable(useExistingShippingAddressRadio);
            click(useExistingShippingAddressRadio);
            waitForElementToBeClickable(continueShippingButton);
            click(continueShippingButton);
            System.out.println("✓ Using existing shipping address");
        } catch (Exception e) {
            System.out.println("❌ Error using existing shipping address: " + e.getMessage());
            throw e;
        }
    }

    public void fillShippingAddress(
            String firstName,
            String lastName,
            String address,
            String city,
            String postcode,
            String country,
            String state) {

        try {
            waitForElementToBeClickable(useNewShippingAddressRadio);
            click(useNewShippingAddressRadio);
            waitForElement(shippingFirstNameField);

            sendKeys(shippingFirstNameField, firstName);
            sendKeys(shippingLastNameField, lastName);
            sendKeys(shippingAddressField, address);
            sendKeys(shippingCityField, city);
            sendKeys(shippingPostcodeField, postcode);

            waitForElement(shippingCountryDropdown);
            selectDropdownByText(shippingCountryDropdown, country);

            waitForElement(shippingStateDropdown);
            selectDropdownByText(shippingStateDropdown, state);

            System.out.println("✓ Shipping address filled");
        } catch (Exception e) {
            System.out.println("❌ Error filling shipping address: " + e.getMessage());
            throw e;
        }
    }

    public void continueToShippingMethod() {
        try {
            waitForElementToBeClickable(continueShippingButton);
            click(continueShippingButton);
            System.out.println("✓ Proceeding to shipping method selection");
        } catch (Exception e) {
            System.out.println("❌ Error continuing to shipping method: " + e.getMessage());
            throw e;
        }
    }

    public void selectShippingMethod() {
        try {
            waitForElement(shippingMethodRadio);
            waitForElementToBeClickable(shippingMethodRadio);
            click(shippingMethodRadio);
            System.out.println("✓ Shipping method selected");
        } catch (Exception e) {
            System.out.println("❌ Error selecting shipping method: " + e.getMessage());
            throw e;
        }
    }

    public void continueToPayment() {
        try {
            waitForElementToBeClickable(continueShippingMethodButton);
            click(continueShippingMethodButton);
            System.out.println("✓ Proceeding to payment");
        } catch (Exception e) {
            System.out.println("❌ Error continuing to payment: " + e.getMessage());
            throw e;
        }
    }

    public boolean isOnShippingAddressStep() {
        try {
            return isElementDisplayed(shippingFirstNameField) || isElementDisplayed(useExistingShippingAddressRadio);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnShippingMethodStep() {
        try {
            return isElementDisplayed(shippingMethodRadio);
        } catch (Exception e) {
            return false;
        }
    }
}