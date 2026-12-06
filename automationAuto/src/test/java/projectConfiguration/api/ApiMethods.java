package projectConfiguration.api;

import io.restassured.http.ContentType;
import projectConfiguration.TestConfig;

import static io.restassured.RestAssured.given;

public class ApiMethods {

    private static final TestConfig CONFIG = TestConfig.INSTANCE;

    public record PostGoodsAdd(String name, Double price) {
    }

    public static long productCreation(String name, double price) {
        return given()
                .baseUri(CONFIG.apiUrl())
                .contentType(ContentType.JSON)
                .body(new PostGoodsAdd(name, price))
                .auth()
                .basic(CONFIG.adminUsername(), CONFIG.adminPassword())
                .when()
                .post("goods/add")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getLong("data.id");
    }

    public static void deleteProduct(Long id) {
        given()
                .baseUri(CONFIG.apiUrl())
                .auth()
                .basic(CONFIG.adminUsername(), CONFIG.adminPassword())
                .when()
                .delete("goods/{id}", id)
                .then()
                .statusCode(200);
    }
}
