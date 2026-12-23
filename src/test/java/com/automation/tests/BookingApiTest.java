package com.automation.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/** Checks the public Restful Booker practice API. No API key is needed. */
public class BookingApiTest {
    private static final String VALID_BOOKING = """
            {
              "firstname": "Test",
              "lastname": "Portfolio",
              "totalprice": 120,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-15" }
            }
            """;

    private RequestSpecification spec;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        spec = new RequestSpecBuilder()
                .setBaseUri("https://restful-booker.herokuapp.com")
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();
    }

    @Test
    public void healthCheckReturns201() {
        given(spec).get("/ping").then().statusCode(201);
    }

    @Test
    public void createdBookingCanBeRead() {
        int id = createBooking();

        given(spec).get("/booking/{id}", id).then()
                .statusCode(200)
                .body("lastname", equalTo("Portfolio"))
                .body("totalprice", equalTo(120))
                .body("bookingdates.checkin", equalTo("2027-01-10"));
    }

    @Test
    public void unknownBookingReturns404() {
        given(spec).get("/booking/{id}", 99999999).then().statusCode(404);
    }

    @Test
    public void deleteWithoutAuthorizationIsRejected() {
        int id = createBooking();

        given(spec).delete("/booking/{id}", id).then().statusCode(403);
        given(spec).get("/booking/{id}", id).then().statusCode(200);
    }

    private int createBooking() {
        return given(spec).body(VALID_BOOKING).post("/booking").then()
                .statusCode(200)
                .body("bookingid", notNullValue())
                .extract().path("bookingid");
    }
}
