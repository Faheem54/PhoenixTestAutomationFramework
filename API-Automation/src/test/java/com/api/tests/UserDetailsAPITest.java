package com.api.tests;

import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import com.api.utils.AuthTokenProvider.*;

import java.io.IOException;

import static com.api.Constants.Role.*;
//import static com.api.Constants.Role.SUP;

public class UserDetailsAPITest {
    @Test
    public void testUserDetailsAPI() throws IOException {

        //ConfigManager config = new ConfigManager();
       Response response= RestAssured.given()
               .baseUri(ConfigManager.getProperty("BASE_URI"))
               .contentType(ContentType.JSON)
               .header("Authorization", AuthTokenProvider.getToken(SUP))
               .when()
               .get("userdetails")
               .then()
               .statusCode(200)
               .log().all()
               .extract().response();

    }


}
