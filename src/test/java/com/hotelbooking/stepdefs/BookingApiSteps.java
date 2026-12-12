package com.hotelbooking.stepdefs;

import com.hotelbooking.api.BookingApiClient;
import com.hotelbooking.config.ConfigManager;
import com.hotelbooking.models.Booking;
import com.hotelbooking.models.BookingDates;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Map;

public class BookingApiSteps {
    private final BookingApiClient apiClient = new BookingApiClient();
    private Response response;
    private String authToken;
    private int createdBookingId;

    @When("I send a health check ping request")
    public void sendPing() {
        response = apiClient.ping();
    }

    @When("I request an auth token with valid credentials")
    public void requestAuthToken() {
        response = apiClient.createToken(
                ConfigManager.get("apiUsername"),
                ConfigManager.get("apiPassword")
        );
    }

    @Given("I have a valid auth token")
    public void ensureValidAuthToken() {
        Response tokenResponse = apiClient.createToken(
                ConfigManager.get("apiUsername"),
                ConfigManager.get("apiPassword")
        );
        Assert.assertEquals(tokenResponse.statusCode(), 200, "Failed to generate auth token");
        authToken = tokenResponse.jsonPath().getString("token");
        Assert.assertNotNull(authToken, "Auth token must not be null");
        Assert.assertFalse(authToken.isBlank(), "Auth token must not be blank");
    }

    @Then("the API response status code should be {int}")
    public void verifyStatusCode(int expectedStatus) {
        Assert.assertEquals(response.statusCode(), expectedStatus,
                "Unexpected status code. Response body: " + response.asString());
    }

    @And("the response should contain a valid auth token")
    public void verifyAuthTokenPresent() {
        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Expected token in auth response");
        Assert.assertFalse(token.isBlank(), "Token should not be blank");
    }

    @When("I create a booking for {string} {string} with price {int} from {string} to {string} and needs {string}")
    public void createBooking(String firstName, String lastName, int price,
                              String checkin, String checkout, String needs) {
        Booking booking = new Booking(firstName, lastName, price, true,
                new BookingDates(checkin, checkout), needs);
        response = apiClient.createBooking(booking);
        if (response.statusCode() == 200) {
            createdBookingId = response.jsonPath().getInt("bookingid");
        }
    }

    @And("the created booking should match firstname {string}, lastname {string}, and price {int}")
    public void verifyCreatedBooking(String expectedFirst, String expectedLast, int expectedPrice) {
        Assert.assertTrue(createdBookingId > 0, "Booking ID should be positive");
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"), expectedFirst);
        Assert.assertEquals(response.jsonPath().getString("booking.lastname"), expectedLast);
        Assert.assertEquals(response.jsonPath().getInt("booking.totalprice"), expectedPrice);
    }

    @When("I fetch the created booking by ID")
    public void fetchCreatedBooking() {
        response = apiClient.getBookingById(createdBookingId);
    }

    @When("I fetch booking with ID {int}")
    public void fetchBookingById(int bookingId) {
        response = apiClient.getBookingById(bookingId);
    }

    @And("the fetched booking firstname should be {string}")
    public void verifyFetchedFirstName(String expectedFirst) {
        Assert.assertEquals(response.jsonPath().getString("firstname"), expectedFirst);
    }

    @And("the fetched booking price should be {int}")
    public void verifyFetchedPrice(int expectedPrice) {
        Assert.assertEquals(response.jsonPath().getInt("totalprice"), expectedPrice);
    }

    @When("I fully update the booking for {string} {string} with price {int} from {string} to {string} and needs {string}")
    public void updateBooking(String firstName, String lastName, int price,
                              String checkin, String checkout, String needs) {
        Booking updated = new Booking(firstName, lastName, price, true,
                new BookingDates(checkin, checkout), needs);
        response = apiClient.updateBooking(createdBookingId, updated, authToken);
    }

    @When("I partially update the booking firstname to {string}")
    public void patchBookingFirstName(String newFirstName) {
        response = apiClient.patchBooking(createdBookingId, Map.of("firstname", newFirstName), authToken);
    }

    @When("I delete the created booking using the auth token")
    public void deleteBooking() {
        response = apiClient.deleteBooking(createdBookingId, authToken);
    }

    @When("I try to delete the created booking without an auth token")
    public void deleteBookingWithoutAuth() {
        response = apiClient.deleteBookingWithoutAuth(createdBookingId);
    }

    @And("I clean up the created booking with a valid token")
    public void cleanupBooking() {
        ensureValidAuthToken();
        Response cleanup = apiClient.deleteBooking(createdBookingId, authToken);
        Assert.assertEquals(cleanup.statusCode(), 201, "Failed to clean up test booking ID " + createdBookingId);
    }
}
