package com.api.tests;

import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import com.api.utils.AuthTokenProvider.*;
import static com.api.utils.SpecUtils.*;


import java.io.IOException;

import static io.restassured.RestAssured.given;
import static com.api.Constants.Role.*;
//import static com.api.Constants.Role.SUP;

public class UserDetailsAPITest {
    @Test
    public void testUserDetailsAPI() throws IOException {

        //ConfigManager config = new ConfigManager();
       given()
               .spec(requestSpec())
               .header("Authorization", AuthTokenProvider.getToken(SUP))
               .when()
               .get("userdetails")
               .then()
               .spec(responseSpec());

    }


}
