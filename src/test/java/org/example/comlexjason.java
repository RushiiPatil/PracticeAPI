package org.example;

import io.restassured.path.json.JsonPath;

public class comlexjason {
    public static void main(String args[]){
        JsonPath j = new JsonPath(payload.courseprice());
        int count= j.getInt("courses.size()");
        System.out.println(count);

        int amount = j.getInt("dashboard.purchaseAmount");
        System.out.println(amount);

        String first = j.getString("courses[0].title");
        System.out.println(first);



    }
}
