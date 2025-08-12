Feature: Hotel Booking

  Scenario: Book a hotel with valid details
    Given I open the hotel booking form
    When I enter valid hotel details
    And I submit the hotel booking form
    Then I should see hotel booking confirmation with submitted data
    And I close the hotel booking browser

  Scenario Outline: Validate mandatory fields prevent submission
    Given I open the hotel booking form
    When I enter hotel details with missing "<Missing Field>"
    And I submit the hotel booking form
    Then I should see an error or the form should not submit for hotel booking
    And I close the hotel booking browser

    Examples:
      | Missing Field   |
      | First Name      |
      | Last Name       |
      | Email           |
      | Phone Number    |
      | Check-In Date   |
      | Check-Out Date  | 
      | Location        |

   Scenario Outline: Validate business rules prevent submission
     Given I open the hotel booking form
     When I enter hotel details with invalid "<Invalid Rule>"
     And I submit the hotel booking form
     Then I should see an error or the form should not submit due to business rule for hotel booking
     And I close the hotel booking browser

     Examples:
       | Invalid Rule                        |
       | Phone number not 10 digits          |
       | Check-in date after check-out date  |
       | Number of guests less than 1        |
