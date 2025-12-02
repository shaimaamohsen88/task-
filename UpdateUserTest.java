package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.Config;
import utils.Payloads;
import io.restassured.RestAssured;

public class UpdateUserTest {

    @BeforeClass
    public void setup(){
        Config.setup();
    }

    @Test
    public void updateUser(){
        Response res = RestAssured.given()
                .contentType("application/json")
                .body(Payloads.updateUser())
                .put("/users/2");

        Assert.assertEquals(res.statusCode(), 200);
    }
}
