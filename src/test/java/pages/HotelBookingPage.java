package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.Resuablefunctions;

public class HotelBookingPage extends Resuablefunctions {
    public HotelBookingPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "firstName")
    private WebElement firstNameField;
    @FindBy(id = "lastName")
    private WebElement lastNameField;
    @FindBy(id = "email")
    private WebElement emailField;
    @FindBy(id = "phone")
    private WebElement phoneField;
    @FindBy(css = "select[name='Room Type']")
    private WebElement roomTypeDropdown;
    @FindBy(id = "guest")
    private WebElement numberOfGuestsField;
    @FindBy(id = "checkIn")
    private WebElement checkInDateField;
    @FindBy(id = "checkOut")
    private WebElement checkOutDateField;
    @FindBy(id = "myRange")
    private WebElement priceSlider;
    @FindBy(id = "yes")
    private WebElement freePickupYesRadio;
    @FindBy(css = "select#rating:first-of-type")
    private WebElement guestRatingDropdown;
    @FindBy(css = "form ul li:nth-of-type(11) select#rating")
    private WebElement locationDropdown;
    @FindBy(id = "message")
    private WebElement messageTextArea;
    @FindBy(id = "submit")
    public WebElement submitButton;

    public void fillFirstName(String firstName) {
        fillTextField(firstNameField, firstName);
    }

    public void fillLastName(String lastName) {
        fillTextField(lastNameField, lastName);
    }

    public void fillEmail(String email) {
        fillTextField(emailField, email);
    }

    public void fillPhone(String phone) {
        fillTextField(phoneField, phone);
    }

    public void selectRoomType(String roomTypeValue) {
        selectDropdownByValue(roomTypeDropdown, roomTypeValue);
    }

    public void setNumberOfGuests(String guests) {
        fillTextField(numberOfGuestsField, guests);
    }

    public void fillCheckInDate(String checkIn) {
        fillTextField(checkInDateField, checkIn);
    }

    public void fillCheckOutDate(String checkOut) {
        fillTextField(checkOutDateField, checkOut);
    }

    public void setPriceSlider(int price) {
        setSliderValue(priceSlider, price);
    }

    public void selectFreePickup(boolean pickup) {
        if (pickup) clickRadioButton(freePickupYesRadio);
    }

    public void selectGuestRating(String rating) {
        selectDropdownByValue(guestRatingDropdown, rating);
    }

    public void selectLocation(String location) {
        selectDropdownByValue(locationDropdown, location);
    }

    public void fillMessage(String message) {
        fillTextField(messageTextArea, message);
    }

    public void fillForm(String firstName, String lastName, String email, String phone,
                         String roomType, String guests, String checkIn, String checkOut,
                         int price, boolean pickup, String rating, String location, String message) {
        fillFirstName(firstName);
        fillLastName(lastName);
        fillEmail(email);
        fillPhone(phone);
        selectRoomType(roomType);
        setNumberOfGuests(guests);
        fillCheckInDate(checkIn);
        fillCheckOutDate(checkOut);
        setPriceSlider(price);
        selectFreePickup(pickup);
        selectGuestRating(rating);
        selectLocation(location);
        fillMessage(message);
    }

    public String getConfirmationOutputText() {
        return super.getConfirmationOutputText();
    }
}