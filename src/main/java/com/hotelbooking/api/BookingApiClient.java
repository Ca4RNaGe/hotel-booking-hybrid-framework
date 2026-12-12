package com.hotelbooking.api;

import com.hotelbooking.models.AuthRequest;
import com.hotelbooking.models.Booking;
import io.restassured.response.Response;

import java.util.Map;

/**
 * Client wrapper for the Restful-Booker REST API endpoints.
 */
public class BookingApiClient extends BaseApiClient {

    public Response ping() {
        return givenBase().get("/ping");
    }

    public Response createToken(String username, String password) {
        return givenBase()
                .body(new AuthRequest(username, password))
                .post("/auth");
    }

    public Response getAllBookingIds() {
        return givenBase().get("/booking");
    }

    public Response getBookingIdsByName(String firstName, String lastName) {
        return givenBase()
                .queryParam("firstname", firstName)
                .queryParam("lastname", lastName)
                .get("/booking");
    }

    public Response getBookingById(int bookingId) {
        return givenBase().get("/booking/" + bookingId);
    }

    public Response createBooking(Booking booking) {
        return givenBase()
                .body(booking)
                .post("/booking");
    }

    public Response updateBooking(int bookingId, Booking booking, String token) {
        return givenAuth(token)
                .body(booking)
                .put("/booking/" + bookingId);
    }

    public Response updateBookingWithoutAuth(int bookingId, Booking booking) {
        return givenBase()
                .body(booking)
                .put("/booking/" + bookingId);
    }

    public Response patchBooking(int bookingId, Map<String, Object> fields, String token) {
        return givenAuth(token)
                .body(fields)
                .patch("/booking/" + bookingId);
    }

    public Response deleteBooking(int bookingId, String token) {
        return givenAuth(token).delete("/booking/" + bookingId);
    }

    public Response deleteBookingWithoutAuth(int bookingId) {
        return givenBase().delete("/booking/" + bookingId);
    }
}
