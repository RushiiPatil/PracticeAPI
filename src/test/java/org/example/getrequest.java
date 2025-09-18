package org.example;

import  io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class getrequest {
    public static void main(String args[]){
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String Response=given().queryParam("key","qaclick123").
                body(payload.Addplace()).when().post("/maps/api/place/add/json").then().assertThat().statusCode(200)
               .extract().response().asString();
        JsonPath js = new JsonPath(Response);
        String id=js.get("place_id");

        given().queryParam("key","qaclick123").header("Content-Type","application/json").body("{\n" +
                "\"place_id\":\"" +id+"\",\n" +
                "\"address\":\"70 winter walk, USA\",\n" +
                "\"key\":\"qaclick123\"\n" +
                "}").when().put("/maps/api/place/update/json").then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
        given().queryParam("key","qaclick123").queryParam("place_id",id).when().get("/maps/api/place/get/json").then().assertThat().log().all().statusCode(200);

    }
}
