package com.api.tests;

import com.api.pojos.UserCredentials;
import com.api.utils.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.IOException;

import static org.hamcrest.Matchers.*;


public class LoginAPITest {
@Test
    public void loginAPITest() throws IOException {
    System.out.println("---------->"+System.getProperty("env"));

   // ConfigManager config = new ConfigManager();
        UserCredentials userCredentials = new UserCredentials("iamfd", "password");
    Response response = RestAssured.given()

            .baseUri(ConfigManager.getProperty("BASE_URI"))

            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .body(userCredentials)
            .log().all()
            .when()
            .post("/login")
            .then()
            .log().all()
            .statusCode(200)
            .body("message", equalTo("Success"))
            .extract()
            .response();


    }
}
