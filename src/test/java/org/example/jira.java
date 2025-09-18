package org.example;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

@Test
public class jira {
    public void post(){
     RestAssured.baseURI="https://rushipatil82087.atlassian.net";
        Response response =given().header("Content-Type","application/json").header("Authorization","Basic cnVzaGlwYXRpbDgyMDg3QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBZUThkM3ZzNVdxQzROUTdnektNaEVVY0YzaUFoSzY2S256M0hvc0gxYjg5UEZJV196UUFGWnZkN3pPMlUyWnZqSWlQWVcycS1ZOUU5X1Y4MHlzQ2Yyb1JmaE9sRjh2dld2a1F3RUlkOW9UbDRrbVliVFY1MGRfdlFSLWFIdWxyNkdNM0pOMEE5Zkx6R3hwLWt1b3BKckVpMmY0NWFVSHNoY3lJMXJLVGlUeFE9RTYzMzQ4QTQ=").body(payload.bug()).when().
            post("/rest/api/2/issue").then().log().all().assertThat().statusCode(201).extract().response();
        String responseString = response.asString();
        JsonPath js=new JsonPath(responseString);
        String id=js.getString("id");
        System.out.println(id);

}}
