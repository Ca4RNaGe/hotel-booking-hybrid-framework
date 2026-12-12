@ui
Feature: Hotel Booking Platform UI Testing

  @smoke
  Scenario: Home page loads and displays available rooms
    Given I open the Hotel Booking home page
    Then the page title should contain "Restful-booker-platform"
    And at least 1 room card should be displayed

  @regression
  Scenario: Submit a valid enquiry via the contact form
    Given I open the Hotel Booking home page
    When I fill the contact form with:
      | name    | Ananya Sen                           |
      | email   | ananya.sen@example.com               |
      | phone   | 01234567890                          |
      | subject | Weekend Stay Inquiry                 |
      | message | Hello, I would like to ask about availability next weekend. |
    And I submit the contact form
    Then a contact confirmation message should be displayed for "Ananya Sen"

  @regression
  Scenario: Negative - Submitting an empty contact form shows validation errors
    Given I open the Hotel Booking home page
    When I submit the contact form
    Then a contact validation error message should be displayed

  @smoke
  Scenario: Admin can log in with valid credentials and log out
    Given I open the Hotel Admin login page
    When I log in as admin with valid credentials
    Then the admin dashboard should be visible
    When I log out from the admin dashboard
    Then the admin dashboard should not be visible

  @regression
  Scenario: Negative - Admin login fails with invalid credentials
    Given I open the Hotel Admin login page
    When I log in with username "admin" and password "wrongpass"
    Then an admin login error message should be displayed
