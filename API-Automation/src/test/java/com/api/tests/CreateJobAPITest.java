
package com.api.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static com.api.utils.SpecUtils.*;

import com.api.pojos.Createjobdetails;
import com.api.pojos.Customer;
import com.api.pojos.CustomerAddressdetails;
import com.api.pojos.Customerproductdetails;
import com.api.pojos.Problem;

public class CreateJobAPITest {

    @Test
    public void createJobAPITest() {

        Customer customer = new Customer(
                "Rahul", "Sharma", "9876543210",
                "", "rahul.sharma@example.com",
                "rahul.alt@example.com"
        );

        Customerproductdetails customerProduct = new Customerproductdetails(
                "2025-04-06T18:30:00.000Z",
                "SN202504061234",
                "123456789012345",
                "123456789012346",
                "https://example.com/invoice/sample-invoice.pdf",
                1, 1
        );

        CustomerAddressdetails customerAddress = new CustomerAddressdetails(
                "C 304", "Jupiter Residency", "MG Road",
                "Bangur Nagar", "Goregaon West", "400104",
                "India", "Maharashtra"
        );

        Problem problem = new Problem(1, "Battery Issue");

        Problem[] problemsArray = new Problem[1];
        problemsArray[0] = problem;

        Createjobdetails createJobDetails = new Createjobdetails(
                0,
                2,
                1,
                1,
                customer,
                customerAddress,
                customerProduct,
                problemsArray
        );

        given()
                .spec(requestSpec())
                .header("Authorization",
                        com.api.utils.AuthTokenProvider.getToken(
                                com.api.Constants.Role.FD))
                .body(createJobDetails)
        .when()
                .post("/job/create")
        .then()
                .log().all();
    }
}
