package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GuestCheckoutPage extends BaseClass {
    protected WebDriver driver;

    @FindBy(id = "input-guest-firstname")
    private WebElement guestFirstNameField;

    @FindBy(id = "input-guest-lastname")
    private WebElement guestLastNameField;

    @FindBy(id = "input-guest-email")
    private WebElement guestEmailField;

    @FindBy(id = "input-guest-address-1")
    private WebElement guestAddressField;

    @FindBy(id = "input-guest-city")
    private WebElement guestCityField;

    @FindBy(id = "input-guest-postcode")
    private WebElement guestPostcodeField;

    @FindBy(id = "input-guest-country")
    private WebElement guestCountryDropdown;

    @FindBy(id = "input-guest-zone")
    private WebElement guestStateDropdown;

    @FindBy(id = "button-guest-address")
    private WebElement continueGuestBillingButton;

    public GuestCheckoutPage(WebDriver driver) {
        super();
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void fillGuestBillingDetails(
            String firstName,
            String lastName,
            String email,
            String address,
            String city,
            String postcode,
            String country,
            String state) {

        try {
            waitForElement(guestFirstNameField);
            sendKeys(guestFirstNameField, firstName);
            sendKeys(guestLastNameField, lastName);
            sendKeys(guestEmailField, email);
            sendKeys(guestAddressField, address);
            sendKeys(guestCityField, city);
            sendKeys(guestPostcodeField, postcode);

            waitForElement(guestCountryDropdown);
            selectDropdownByText(guestCountryDropdown, country);

            waitForElement(guestStateDropdown);
            selectDropdownByText(guestStateDropdown, state);

            System.out.println("✓ Guest billing details filled");
        } catch (Exception e) {
            System.out.println("❌ Error filling guest billing details: " + e.getMessage());
            throw e;
        }
    }

    public void continueToBillingAddress() {
        try {
            waitForElementToBeClickable(continueGuestBillingButton);
            click(continueGuestBillingButton);
            System.out.println("✓ Proceeding to shipping address");
        } catch (Exception e) {
            System.out.println("❌ Error continuing to billing address: " + e.getMessage());
            throw e;
        }
    }

    public boolean isOnGuestBillingStep() {
        try {
            return isElementDisplayed(guestFirstNameField);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isOnGuestCheckoutPage() {
        try {
            return isElementDisplayed(guestFirstNameField) && isElementDisplayed(guestEmailField);
        } catch (Exception e) {
            return false;
        }
    }
}