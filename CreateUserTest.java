package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.Config;
import utils.Payloads;
import io.restassured.RestAssured;

public class CreateUserTest {

    @BeforeClass
    public void setup(){
        Config.setup();
    }

    @Test
    public void createUser(){
        Response res = RestAssured.given()
                .contentType("application/json")
                .body(Payloads.createUser())
                .post("/users");

        Assert.assertEquals(res.statusCode(), 201);
    }
}
