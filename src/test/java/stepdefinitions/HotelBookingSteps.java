package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.HotelBookingPage;
import org.testng.Assert;
import baseclass.Libraryclass;
import utils.ExcelReader;

import java.io.File;
import java.util.Map;

public class HotelBookingSteps {
    private HotelBookingPage hotelPage;
    private static final String EXCEL_PATH = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator + "TestData.xlsx";

    @Given("I open the hotel booking form")
    public void openHotelBookingForm() {
        Libraryclass.setDriver();
        WebDriver driver = Libraryclass.getDriver();
        driver.get("https://webapps.tekstac.com/TicketBooking/HotelBooking.html");
        hotelPage = new HotelBookingPage(driver);
    }

    @When("I enter valid hotel details")
    public void enterHotelDetails() {
        Map<String, String> data = ExcelReader.getTestData(EXCEL_PATH, "HotelBooking", "ValidBooking");
        fillHotelForm(data);
    }

    @When("I enter hotel details with missing {string}")
    public void enterHotelDetailsWithMissingField(String missingField) {
        String testCase = "Missing" + missingField.replace(" ", "");
        Map<String, String> data = ExcelReader.getTestData(EXCEL_PATH, "HotelBooking", testCase);
        fillHotelForm(data);
    }

    @When("I enter hotel details with invalid {string}")
    public void enterHotelDetailsWithInvalidRule(String invalidRule) {
        String testCase = "";
        if (invalidRule.contains("Phone")) testCase = "InvalidPhone";
        else if (invalidRule.contains("Check-in")) testCase = "InvalidCheckIn";
        else if (invalidRule.contains("guests")) testCase = "InvalidGuests";

        Map<String, String> data = ExcelReader.getTestData(EXCEL_PATH, "HotelBooking", testCase);
        fillHotelForm(data);
    }

    private void fillHotelForm(Map<String, String> data) {
        boolean pickup = Boolean.parseBoolean(data.get("Pickup"));
        int price = data.get("Price").isEmpty() ? 0 : Integer.parseInt(data.get("Price"));
        String guests = data.get("Guests");

        hotelPage.fillForm(
            data.get("FirstName"),
            data.get("LastName"),
            data.get("Email"),
            data.get("Phone"),
            data.get("RoomType"),
            guests,
            data.get("CheckIn"),
            data.get("CheckOut"),
            price,
            pickup,
            data.get("Rating"),
            data.get("Location"),
            data.get("Message")
        );
    }

    @And("I submit the hotel booking form")
    public void submitHotelForm() {
        hotelPage.clickElement(hotelPage.submitButton);
    }

    @Then("I should see hotel booking confirmation with submitted data")
    public void verifyHotelBooking() {
        String output = hotelPage.getConfirmationOutputText();
        Assert.assertFalse(output.isEmpty(), "Hotel booking failed: No output.");
        System.out.println("Hotel Confirmed: " + output);
    }

    @Then("I should see an error or the form should not submit for hotel booking")
    public void verifyHotelBookingError() {
        String output = hotelPage.getConfirmationOutputText();
        Assert.assertTrue(output.isEmpty(), "Form should not submit with missing field.");
        System.out.println("Hotel form blocked (missing field).");
    }

    @Then("I should see an error or the form should not submit due to business rule for hotel booking")
    public void verifyHotelBookingBusinessRuleError() {
        String output = hotelPage.getConfirmationOutputText();
        Assert.assertTrue(output.isEmpty(), "Business rule violation should block submission.");
        System.out.println("Hotel form blocked (business rule).");
    }

    @And("I close the hotel booking browser")
    public void closeBrowser() {
        Libraryclass.quitDriver();
    }
}