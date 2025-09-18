package org.example;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;

public class oauth {
@Test
    public void oauth(){
    String Response=given().formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com").formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W").formParam("grant_type","client_credentials").formParam("scope","trust")
            .when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token\n" +
                    "\n").asString();
    System.out.println(Response);
    JsonPath js=new JsonPath(Response);
    String id=js.getString("access_token");
    System.out.println(id);

    responseget r=given().queryParam("access_token",id).when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(responseget.class);
    System.out.println(r.getInstructor());
    System.out.println(r.getCourses().getApi().get(1).getCourseTitle());
    List<automation> w =r.getCourses().getWebAutomation();
    System.out.println(w);
    ArrayList<String> a=new ArrayList<>();
    for (int i=0;i<w.size();i++){
        a.add(w.get(i).getCourseTitle());
    }
    System.out.println((a));


    }
}
