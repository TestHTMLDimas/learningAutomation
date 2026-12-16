package allure.pageObjectTaskOne;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static allure.pageObjectTaskOne.MainPage.*;
import static allure.pageObjectTaskOne.MainPage.CONFIG;
import static allure.pageObjectTaskOne.MainPage.idProduct;

@DisplayName("Тесты главной страницы SmartShop")
public class MainPageTest extends AllureTestBase {

    @BeforeEach
    @Step("Подготовка теста: создание товара через API и открытие UI")
    void setup() {
        Configuration.timeout = CONFIG.elementSearchTimeoutMs();
        idProduct = ApiMethods.productCreation(name, CONFIG.starterProductPrice());
        openShop();
    }

    @AfterEach
    @Step("Очистка данных после теста")
    void cleanup() {
        if (idProduct != null) {
            ApiMethods.deleteProduct(idProduct);
        }
    }

    @Test
    @DisplayName("Перемещение товара в корзину методом dragAndDrop")
    void dragAndDropAssert() {
        addProductToCart();
    }

    @Test
    @DisplayName("Отображение логотипа")
    void logoDisplay() {
        checkLogo();
    }

    @Test
    @DisplayName("Перемещение товара в корзину и удаление из корзины")
    void dragAndDropAndRemovingFromTheCart() {
        addProductToCart();
        openCart();
        checkProductIsInCart();
        removeProductFromCart();
        checkProductIsNotInCart();
    }

    @Test
    @DisplayName("Отображение кнопок Корзина и Администрирование")
    void displayButton() {
        checkCartButton();
        checkAdminButton();
    }
}

