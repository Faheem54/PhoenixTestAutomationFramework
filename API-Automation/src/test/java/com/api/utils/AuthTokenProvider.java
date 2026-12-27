
package com.api.utils;

import com.api.Constants.Role;
import com.api.pojos.UserCredentials;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.config.HttpClientConfig;

import static com.api.Constants.Role.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class AuthTokenProvider {

    private AuthTokenProvider() {
    }

    public static String getToken(Role role) {

        UserCredentials userCredentials = null;

        if (role == FD) {
            userCredentials = new UserCredentials("iamfd", "password");
        } else if (role == SUP) {
            userCredentials = new UserCredentials("iamsup", "password");
        } else if (role == ENG) {
            userCredentials = new UserCredentials("iameng", "password");
        } else if (role == QC) {
            userCredentials = new UserCredentials("iamqc", "password");
        }

        if (userCredentials == null) {
            throw new IllegalArgumentException("Invalid user role: " + role);
        }

        String token = given()
                .config(RestAssured.config()
                        .httpClient(HttpClientConfig.httpClientConfig()
                                .setParam("http.connection.timeout", 30000)
                                .setParam("http.socket.timeout", 30000)))
                .baseUri(ConfigManager.getProperty("BASE_URI"))
                .contentType(ContentType.JSON)
                .body(userCredentials)
                .when()
                .post("/login")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("message", equalTo("Success"))
                .extract()
                .path("data.token");

        return token;
    }
}
