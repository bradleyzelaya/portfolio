package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest {

    @Test
    public void getAvailablePetsTest() {
        // GET all pets with status = available
        Response response = RestAssured
                .given()
                .baseUri("https://petstore.swagger.io/v2")
                .when()
                .get("/pet/findByStatus?status=available");

        // Print response for inspection
        System.out.println(response.getBody().asString());

        // Assert request succeeded
        Assert.assertEquals(response.getStatusCode(), 200);

        // Assert response contains at least one pet or empty array (both okay)
        Assert.assertTrue(response.getBody().asString().startsWith("["));
    }
}