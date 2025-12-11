package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoggedInCheckoutPage extends BaseClass {
    protected WebDriver driver;

    // Logged-in Billing Details (payment prefix)
    @FindBy(id = "input-payment-firstname")
    private WebElement firstNameField;

    @FindBy(id = "input-payment-lastname")
    private WebElement lastNameField;

    @FindBy(id = "input-payment-address-1")
    private WebElement addressField;

    @FindBy(id = "input-payment-city")
    private WebElement cityField;

    @FindBy(id = "input-payment-postcode")
    private WebElement postcodeField;

    @FindBy(id = "input-payment-country")
    private WebElement countryDropdown;

    @FindBy(id = "input-payment-zone")
    private WebElement stateDropdown;

    @FindBy(id = "button-payment-address")
    private WebElement continueBillingButton;

    // Existing Address Selection
    @FindBy(xpath = "//input[@name='payment_address'][@value='existing']")
    private WebElement useExistingAddressRadio;

    @FindBy(xpath = "//input[@name='payment_address'][@value='new']")
    private WebElement useNewAddressRadio;

    public LoggedInCheckoutPage(WebDriver driver) {
        super();
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void useExistingAddress() {
        try {
            waitForElementToBeClickable(useExistingAddressRadio);
            click(useExistingAddressRadio);
            waitForElementToBeClickable(continueBillingButton);
            click(continueBillingButton);
            System.out.println(" Using existing address");
        } catch (Exception e) {
            System.out.println(" Error using existing address: " + e.getMessage());
            throw e;
        }
    }

    public void useNewBillingAddress() {
        try {
            waitForElementToBeClickable(useNewAddressRadio);
            click(useNewAddressRadio);
            System.out.println(" Using new billing address");
        } catch (Exception e) {
            System.out.println("Error selecting new address: " + e.getMessage());
            throw e;
        }
    }

    public void fillLoggedInBillingDetails(
            String firstName,
            String lastName,
            String address,
            String city,
            String postcode,
            String country,
            String state) {

        try {
            waitForElement(firstNameField);
            sendKeys(firstNameField, firstName);
            sendKeys(lastNameField, lastName);
            sendKeys(addressField, address);
            sendKeys(cityField, city);
            sendKeys(postcodeField, postcode);

            waitForElement(countryDropdown);
            selectDropdownByText(countryDropdown, country);

            waitForElement(stateDropdown);
            selectDropdownByText(stateDropdown, state);

            System.out.println(" Logged-in billing details filled");
        } catch (Exception e) {
            System.out.println(" Error filling logged-in billing details: " + e.getMessage());
            throw e;
        }
    }

    public void continueToShipping() {
        try {
            waitForElementToBeClickable(continueBillingButton);
            click(continueBillingButton);
            System.out.println("Proceeding to shipping");
        } catch (Exception e) {
            System.out.println(" Error continuing to shipping: " + e.getMessage());
            throw e;
        }
    }

    public boolean isOnLoggedInBillingStep() {
        try {
            return isElementDisplayed(firstNameField);
        } catch (Exception e) {
            return false;
        }
    }
}
