@api
Feature: Restful-Booker API CRUD and Auth Testing

  @smoke
  Scenario: Health check endpoint confirms API is online
    When I send a health check ping request
    Then the API response status code should be 201

  @smoke
  Scenario: Generate an authentication token with valid credentials
    When I request an auth token with valid credentials
    Then the API response status code should be 200
    And the response should contain a valid auth token

  @regression
  Scenario: Complete booking lifecycle (Create, Read, Update, Patch, Delete)
    Given I have a valid auth token
    When I create a booking for "Aarav" "Sharma" with price 250 from "2026-12-20" to "2026-12-24" and needs "Breakfast"
    Then the API response status code should be 200
    And the created booking should match firstname "Aarav", lastname "Sharma", and price 250
    When I fetch the created booking by ID
    Then the API response status code should be 200
    And the fetched booking firstname should be "Aarav"
    When I fully update the booking for "Aarav" "Verma" with price 320 from "2026-12-20" to "2026-12-26" and needs "Dinner"
    Then the API response status code should be 200
    And the fetched booking price should be 320
    When I partially update the booking firstname to "Rohan"
    Then the API response status code should be 200
    And the fetched booking firstname should be "Rohan"
    When I delete the created booking using the auth token
    Then the API response status code should be 201
    When I fetch the created booking by ID
    Then the API response status code should be 404

  @regression
  Scenario: Negative - Fetch a non-existent booking returns 404
    When I fetch booking with ID 99999999
    Then the API response status code should be 404

  @regression
  Scenario: Negative - Deleting a booking without auth token returns 403
    When I create a booking for "Priya" "Nair" with price 180 from "2026-12-22" to "2026-12-25" and needs "Airport Pickup"
    Then the API response status code should be 200
    When I try to delete the created booking without an auth token
    Then the API response status code should be 403
    And I clean up the created booking with a valid token
