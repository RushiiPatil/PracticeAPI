package org.example;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
import jdk.jfr.DataAmount;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dynamicjson {

    @Test(dataProvider = "bookdata1")
    public void book(String isbn,String aisle){
        RestAssured.baseURI= "http://216.10.245.166";
        String response=given().body(payload.audibook(isbn,aisle)).
                when().post("/Library/Addbook.php").
                then().assertThat().statusCode(200).
                extract().response().asString();
        JsonPath j =new JsonPath(response);
        String id=j.getString("ID");
        System.out.println(id);
    }

    @DataProvider(name = "bookdata1")
    public Object[][] data() {
        return new Object[][]{
                {"GARG", "42512"},
                {"45145", "RAGAER"}
        };
    }
}
