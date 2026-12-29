
package com.api.tests;

import static com.api.utils.AuthTokenProvider.*;
import static com.api.utils.ConfigManager.*;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import org.testng.annotations.Test;
import org.hamcrest.Matchers;

import com.api.Constants.Role;
import static com.api.utils.SpecUtils.*;


public class MasterAPITest {

    @Test
    public void verifyMasterAPIResponse() {

        System.out.println("STEP 1: Starting test");

        String token = getToken(Role.FD);

        System.out.println("STEP 2: Token generated successfully");

        RestAssured.given()
                .spec(requestSpec())
                .header("Authorization", token)
                .when()
                .post("/master")
                .then()
                .spec(responseSpec())
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(
                        "response-schema/MasterAPIResponseSchema.json"));

        System.out.println("STEP 3: API response received");
    }
}
