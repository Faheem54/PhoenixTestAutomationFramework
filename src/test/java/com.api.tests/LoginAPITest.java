package com.api.tests;

import com.api.pojos.UserCredentials;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;


public class LoginAPITest {
@Test
    public void loginAPITest() {

        UserCredentials userCredentials = new UserCredentials("iamfd", "password");
    Response response = RestAssured.given()
            .baseUri("http://64.227.160.186:9000/v1")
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
