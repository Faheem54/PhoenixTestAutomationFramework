package com.api.tests;

import com.api.pojos.UserCredentials;
import com.api.utils.SpecUtils;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class LoginAPITest {

    @Test
    public void loginAPITest() {

        System.out.println("Environment: " + System.getProperty("env"));

        UserCredentials userCredentials =
                new UserCredentials("iamfd", "password");

        given()
                .spec(SpecUtils.requestSpec())
                .body(userCredentials)
                .when()
                .post("/login")
                .then()
                .spec(SpecUtils.responseSpec())
                // .log().all()
                // .statusCode(200)
                .body("message", equalTo("Success"));
    }
}