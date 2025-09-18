package org.example;
import java.io.File;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ecom {
    public static void main(String args[]) {
       RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
       loginrequest loginrequest=new loginrequest();
       loginrequest.setUserEmail("rushipatil82087@gmail.com");
       loginrequest.setUserPassword("Rushi@989091");

       RequestSpecification reqlog= given().spec(req).body(loginrequest);
       Loginresponse r=reqlog.when().post("/api/ecom/auth/login").then().extract().response().as(Loginresponse.class);
       String token =r.getToken();
       String Id=r.getUserId();

        RequestSpecification productreq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", token)
                .build();

        Response o = given().spec(productreq)
                .multiPart("productName", "qwerty")
                .multiPart("productAddedBy", Id)
                .multiPart("productCategory", "fashion")
                .multiPart("productSubCategory", "shirts")
                .multiPart("productPrice", "11500")
                .multiPart("productDescription", "Adidas Originals")
                .multiPart("productFor", "women")
                .multiPart("productImage", new File("C:/Users/admin/Pictures/hd pic.jpg"))
                .when()
                .post("/api/ecom/product/add-product")
                .then()
                .log().all()
                .extract().response();

        String jsonResponse = o.asString();

        JsonPath j = new JsonPath(jsonResponse);
        String productID = j.getString("productId");
        System.out.println("Created Product ID: " + productID);

        RequestSpecification orderBaseReq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", token)
                .setContentType(ContentType.JSON)
                .build();

        String orderPayload = "{\n" +
                "  \"orders\": [\n" +
                "    {\n" +
                "      \"country\": \"India\",\n" +
                "      \"productOrderedId\": \"" + productID + "\"\n" +
                "    }\n" +
                "  ]\n" +
                "}";

        Response orderResponse = given().spec(orderBaseReq).body(orderPayload)
                .when().post("/api/ecom/order/create-order")
                .then().log().all()
                .extract().response();

        String orderId = orderResponse.jsonPath().getString("orders[0]");
        System.out.println("Order ID: " + orderId);
        RequestSpecification deleteProdReq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", token)
                .build();

        Response delProdResponse = given().spec(deleteProdReq)
                .pathParam("productId", productID)   // productID you saved earlier
                .when()
                .delete("/api/ecom/product/delete-product/{productId}")
                .then()
                .log().all()
                .extract().response();

        System.out.println("Delete Product Response: " + delProdResponse.asString());

        RequestSpecification deleteOrderReq = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", token)
                .build();

        Response delOrderResponse = given().spec(deleteOrderReq)
                .pathParam("orderId", orderId)   // orderId you got after placing order
                .when()
                .delete("/api/ecom/order/delete-order/{orderId}")
                .then()
                .log().all()
                .extract().response();

        System.out.println("Delete Order Response: " + delOrderResponse.asString());






    }
}