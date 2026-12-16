package allure.pageObjectTaskOne;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class ApiMethods {

    private static final TestConfig CONFIG = TestConfig.INSTANCE;

    public record PostGoodsAdd(String name, Double price) {
    }

    @Step("Создание товара {name} по цене {price}")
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

    @Step("Удаление товара с id={id}")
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
