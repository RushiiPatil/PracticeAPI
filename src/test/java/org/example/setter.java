package org.example;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;

public class setter {
    public static void main(String args[]){
        place p=new place();
        p.setAccuracy(50);
        p.setName("Frontline house");
        p.setPhone_number("9890912747");
        p.setAddress("29, side layout, cohen 09");
        List<String> mylist=new ArrayList<String>();
        mylist.add("shoe park");
        mylist.add("shop");
        p.setTypes(mylist);
        location l=new location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        p.setLocation(l);

        RestAssured.baseURI="https://rahulshettyacademy.com";

        RequestSpecification req =new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key","qaclick123").build();
        Response res=given().spec(req).body(p).when().post("/maps/api/place/add/json").then()
                .log().all().assertThat().statusCode(200).extract().response();
        String responsestring=res.asString();
        System.out.println(responsestring);

    }

}
