Feature: Ticket Booking

  Scenario: Book a ticket with valid details
    Given I open the ticket booking form
    When I enter valid ticket details
    And I submit the ticket booking form
    Then I should see ticket booking confirmation with submitted data
    And I close the ticket booking browser

  Scenario Outline: Validate mandatory fields prevent submission
    Given I open the ticket booking form
    When I enter ticket details with missing "<Missing Field>"
    And I submit the ticket booking form
    Then I should see an error or the form should not submit for ticket booking
    And I close the ticket booking browser 

    Examples:
      | Missing Field    |
      | From             |
      | To               |
      | Boarding Point   |
      | Dropping Point   |
      | Date             |
      | Name             |
      | Phone Number     |

   Scenario Outline: Validate business rules prevent submission
     Given I open the ticket booking form
     When I enter ticket details with invalid "<Invalid Rule>"
     And I submit the ticket booking form
     Then I should see an error or the form should not submit due to business rule for ticket booking
     And I close the ticket booking browser

     Examples:
       | Invalid Rule               |
       | Phone number not 10 digits |
       | Date not in future         |
