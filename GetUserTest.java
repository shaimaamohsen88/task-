package tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.Config;
import io.restassured.RestAssured;

public class GetUserTest {

    @BeforeClass
    public void setup(){
        Config.setup();
    }

    @Test
    public void getUser(){
        Response res = RestAssured.given().get("/users/2");
        Assert.assertEquals(res.statusCode(), 200);
    }
}
