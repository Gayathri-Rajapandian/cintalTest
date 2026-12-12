package com.assignment.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.*;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class BookingApiTest {
	private static int bookingId;
	private static String token;
	private static final String BODY = "{\"firstname\":\"Taylor\",\"lastname\":\"Test\",\"totalprice\":450,\"depositpaid\":true,"
			+ "\"bookingdates\":{\"checkin\":\"2026-12-15\",\"checkout\":\"2026-12-20\"},"
			+ "\"additionalneeds\":\"Breakfast\"}";

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = System.getProperty("api.baseUrl", "https://restful-booker.herokuapp.com");
	}

	@Test
	public void bookingCrudWorkflow() {
		bookingId = given().contentType(ContentType.JSON).body(BODY).when().post("/booking").then().statusCode(200)
				.body("bookingid", notNullValue()).extract().path("bookingid");
		given().when().get("/booking/{id}", bookingId).then().statusCode(200).body("firstname", equalTo("Taylor"))
				.body(matchesJsonSchemaInClasspath("schemas/booking-schema.json"));
		token = given().contentType(ContentType.JSON).body("{\"username\":\"admin\",\"password\":\"password123\"}")
				.when().post("/auth").then().statusCode(200).body("token", not(emptyOrNullString())).extract()
				.path("token");
		given().contentType(ContentType.JSON).cookie("token", token).body(BODY.replace("Taylor", "Updated")).when()
				.put("/booking/{id}", bookingId).then().statusCode(200).body("firstname", equalTo("Updated"));
		given().cookie("token", token).when().delete("/booking/{id}", bookingId).then().statusCode(201);
		given().when().get("/booking/{id}", bookingId).then().statusCode(404);
	}

	@Test
	public void updateWithoutTokenIsForbidden() {
		given().contentType(ContentType.JSON).body(BODY).when().put("/booking/1").then().statusCode(403);
	}

	@Test
	public void unknownBookingIdReturnsNotFound() {
		given().when().get("/booking/999999999").then().statusCode(404);
	}

	@Test
	public void malformedJsonIsRejected() {
		given().contentType(ContentType.JSON).body("{ invalid json }").when().post("/booking").then()
				.statusCode(not(equalTo(200)));
	}
}