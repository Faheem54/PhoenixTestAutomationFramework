
package com.api.tests;

import org.testng.annotations.Test;

import com.api.utils.ConfigManager;
import com.api.utils.AuthTokenProvider;
import com.api.Constants.Role;

import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static com.api.utils.SpecUtils.*;

import org.hamcrest.Matchers;

public class CountAPITest {

    @Test
    public void verifyCountAPIResponse() {

        given()
                .spec(requestSpec())
                
                .header("Authorization", AuthTokenProvider.getToken(Role.FD))
                .when()
                .get("/dashboard/count")
                .then()
                .spec(responseSpec())
                .body("data.size()", Matchers.greaterThan(0))
                .body("data.count",
                        Matchers.everyItem(Matchers.greaterThanOrEqualTo(0)))
                .body("data.label", Matchers.not(Matchers.empty()))
                .body("data.key", Matchers.not(Matchers.empty()))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(
                        "response-schema/CountAPIResponseSchemaFD.json"));
    }
}
