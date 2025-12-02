package utils;
import io.restassured.RestAssured;

public class Config {
    public static void setup(){
        RestAssured.baseURI = "https://reqres.in/api";
    }
}
