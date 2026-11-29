package seleniumAndSelenide.api;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class ApiMethods {
    private static final String BASE_URL = "http://localhost:8080/";
    public record postGoodsAdd(String name, Double price) { }

    public static long productCreation(String name, double price){

            return given()
                    .contentType(ContentType.JSON)
                    .body(new ApiMethods.postGoodsAdd(name, price))
                    .auth()
                    .basic("admin", "secret123")
                    .post(BASE_URL + "goods/add")
                    .then()
                    .log().all()
                    .statusCode(200)
                    .extract()
                    .jsonPath()
                    .getLong("data.id");
    }

    public static void deleteProduct(Long id){
        given()
                .auth()
                .basic("admin", "secret123")
                .delete(BASE_URL + "goods/" + id)
                .then()
                .log().all()
                .statusCode(200);
    }
}
