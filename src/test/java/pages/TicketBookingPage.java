package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.Resuablefunctions;

public class TicketBookingPage extends Resuablefunctions {
    public TicketBookingPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "from")
    private WebElement fromField;
    @FindBy(id = "to")
    private WebElement toField;
    @FindBy(id = "boarding")
    private WebElement boardingPointField;
    @FindBy(id = "dropping")
    private WebElement droppingPointField;
    @FindBy(id = "date")
    private WebElement dateField;
    @FindBy(id = "Time")
    private WebElement timeDropdown;
    @FindBy(id = "bus")
    private WebElement busTypeDropdown;
    @FindBy(id = "name")
    private WebElement nameField;
    @FindBy(id = "phone")
    private WebElement phoneField;
    @FindBy(id = "male")
    private WebElement maleRadio;
    @FindBy(id = "female")
    private WebElement femaleRadio;
    @FindBy(id = "other")
    private WebElement otherRadio;
    @FindBy(id = "country")
    private WebElement countryDropdown;
    @FindBy(id = "address")
    private WebElement addressTextArea;
    @FindBy(id = "submit")
    public WebElement submitButton;

    public void fillFrom(String from) {
        fillTextField(fromField, from);
    }

    public void fillTo(String to) {
        fillTextField(toField, to);
    }

    public void fillBoardingPoint(String boarding) {
        fillTextField(boardingPointField, boarding);
    }

    public void fillDroppingPoint(String dropping) {
        fillTextField(droppingPointField, dropping);
    }

    public void fillDate(String date) {
        fillTextField(dateField, date);
    }

    public void selectTime(String time) {
        selectDropdownByValue(timeDropdown, time);
    }

    public void selectBusType(String busType) {
        selectDropdownByValue(busTypeDropdown, busType);
    }

    public void fillName(String name) {
        fillTextField(nameField, name);
    }

    public void fillPhone(String phone) {
        fillTextField(phoneField, phone);
    }

    public void selectGender(String gender) {
        switch (gender.toLowerCase()) {
            case "male": clickRadioButton(maleRadio); break;
            case "female": clickRadioButton(femaleRadio); break;
            case "other": clickRadioButton(otherRadio); break;
        }
    }

    public void selectCountry(String country) {
        selectDropdownByValue(countryDropdown, country);
    }

    public void fillAddress(String address) {
        fillTextField(addressTextArea, address);
    }

    public void fillForm(String from, String to, String boarding, String dropping,
                         String date, String time, String busType,
                         String name, String phone, String gender,
                         String country, String address) {
        fillFrom(from);
        fillTo(to);
        fillBoardingPoint(boarding);
        fillDroppingPoint(dropping);
        fillDate(date);
        selectTime(time);
        selectBusType(busType);
        fillName(name);
        fillPhone(phone);
        selectGender(gender);
        selectCountry(country);
        fillAddress(address);
    }

    public String getConfirmationOutputText() {
        return super.getConfirmationOutputText();
    }
}