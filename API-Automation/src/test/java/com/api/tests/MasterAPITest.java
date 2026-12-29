
package com.api.tests;

import static com.api.utils.AuthTokenProvider.*;
import static com.api.utils.ConfigManager.*;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import org.testng.annotations.Test;
import org.hamcrest.Matchers;

import com.api.Constants.Role;

public class MasterAPITest {

    @Test
    public void verifyMasterAPIResponse() {

        System.out.println("STEP 1: Starting test");

        String token = getToken(Role.FD);

        System.out.println("STEP 2: Token generated successfully");

        Response response = RestAssured.given()
                .baseUri(getProperty("BASE_URI"))
                .header("Authorization", token)
                .contentType("")
                .log().all()
                .when()
                .post("/master")
                .then()
                .log().all()
                .statusCode(200)
                .time(Matchers.lessThan(2000L))
                .body("message", Matchers.equalTo("Success"))
                .body("data", Matchers.notNullValue())
                .body("data", Matchers.hasKey("mst_oem"))
                .body("data.mst_oem.size", Matchers.greaterThan(0))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(
                        "response-schema/MasterAPIResponseSchema.json"))
                .extract().response();

        System.out.println("STEP 3: API response received");
    }
}
