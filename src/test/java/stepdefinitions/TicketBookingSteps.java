package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.TicketBookingPage;
import org.testng.Assert;
import baseclass.Libraryclass;
import utils.ExcelReader;

import java.io.File;
import java.util.Map;

public class TicketBookingSteps {
    private TicketBookingPage ticketPage;
    private static final String EXCEL_PATH = "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator + "TestData.xlsx";

    @Given("I open the ticket booking form")
    public void openTicketBookingForm() {
        Libraryclass.setDriver();
        WebDriver driver = Libraryclass.getDriver();
        driver.get("https://webapps.tekstac.com/TicketBooking/TicketBookingForm.html");
        ticketPage = new TicketBookingPage(driver);
    }

    @When("I enter valid ticket details")
    public void enterTicketDetails() {
        Map<String, String> data = ExcelReader.getTestData(EXCEL_PATH, "TicketBooking", "ValidBooking");
        fillTicketForm(data);
    }

    @When("I enter ticket details with missing {string}")
    public void enterTicketDetailsWithMissingField(String missingField) {
        String testCase = "Missing" + missingField.replace(" ", "");
        Map<String, String> data = ExcelReader.getTestData(EXCEL_PATH, "TicketBooking", testCase);
        fillTicketForm(data);
    }

    @When("I enter ticket details with invalid {string}")
    public void enterTicketDetailsWithInvalidRule(String invalidRule) {
        String testCase = invalidRule.contains("Phone") ? "InvalidPhone" : "InvalidDate";
        Map<String, String> data = ExcelReader.getTestData(EXCEL_PATH, "TicketBooking", testCase);
        fillTicketForm(data);
    }

    private void fillTicketForm(Map<String, String> data) {
        ticketPage.fillForm(
            data.get("From"),
            data.get("To"),
            data.get("Boarding"),
            data.get("Dropping"),
            data.get("Date"),
            data.get("Time"),
            data.get("BusType"),
            data.get("Name"),
            data.get("Phone"),
            data.get("Gender"),
            data.get("Country"),
            data.get("Address")
        );
    }

    @And("I submit the ticket booking form")
    public void submitTicketForm() {
        ticketPage.clickElement(ticketPage.submitButton);
    }

    @Then("I should see ticket booking confirmation with submitted data")
    public void verifyTicketBooking() {
        String output = ticketPage.getConfirmationOutputText();
        Assert.assertFalse(output.isEmpty(), "Ticket booking failed: No output.");
        System.out.println("Ticket Confirmed: " + output);
    }

    @Then("I should see an error or the form should not submit for ticket booking")
    public void verifyTicketBookingError() {
        String output = ticketPage.getConfirmationOutputText();
        Assert.assertTrue(output.isEmpty(), "Form should not submit with missing field.");
        System.out.println("Ticket form blocked (missing field).");
    }

    @Then("I should see an error or the form should not submit due to business rule for ticket booking")
    public void verifyTicketBookingBusinessRuleError() {
        String output = ticketPage.getConfirmationOutputText();
        Assert.assertTrue(output.isEmpty(), "Business rule violation should block submission.");
        System.out.println("Ticket form blocked (business rule).");
    }

    @And("I close the ticket booking browser")
    public void closeBrowser() {
        Libraryclass.quitDriver();
    }
}