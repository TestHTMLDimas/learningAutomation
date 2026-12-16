package allure.pageObjectTaskTwo;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static allure.pageObjectTaskTwo.MainPage.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

@DisplayName("Тесты по добавлению/удалению товаров")
public class Task_2_Test {
    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);
    String name = generateText(5);

    @BeforeEach
    @Step("Подготовка теста: авторизация в админ консоле")
    void setup() {
        Configuration.timeout = CONFIG.elementSearchTimeoutMs();
        open(CONFIG.uiUrl());
        authorization();
    }

    @AfterEach
    @Step("Закрытие браузера")
    void closeBrowser() {
        Selenide.closeWebDriver();
    }

    @Test
    @DisplayName("Добавление 3-х единиц товара и оплата")
    void task_2_1_verifyingTheDisplayOfItemsInTheShoppingCart() {
        productName.setValue(name);
        productPrice.setValue(String.valueOf(generateNumber));
        buttonAddProduct .click();
        returnToMainPage.click();
        manyClick(3);
        popUp.shouldHave(text(name + " (1 шт.) добавлен в корзину"));
        buttonCard.click();
        buttonPlaceAnOrder.click();
        popUpCollection.shouldHave(exactText("Заказ принят в обработку!"));
    }

    @Test
    @DisplayName("Добавление 3-х единиц товара и счётчик общей стоимости в корзине")
    void task_2_2_verifyingCountPrice() {
        Integer totalCost = generateNumber * 3;

        productName.setValue(name);
        productPrice.setValue(String.valueOf(generateNumber));
        buttonAddProduct .click();
        returnToMainPage.click();
        manyClick(3);
        buttonCard.click();
        totalPrice.shouldHave(exactText(String.valueOf(totalCost)));
    }

    @Test
    @DisplayName("Добавление товара в админке и уведомление после оплаты")
    void task_2_3_notificationOfProductAddition() {
        String name = generateText(5);

        productName.setValue(name);
        productPrice.setValue(String.valueOf(generateNumber));
        buttonAddProduct .click();
        popUp.shouldHave(exactText("Товар успешно добавлен!"));
    }

    @Test
    @DisplayName("Редактирование товара и применение изменений")
    void task_2_4_productEditing() {
        MainPage adminPage = page(MainPage.class);

        MainPage.ProductUpdateResult result =
                adminPage.updateFirstProductPrice(generateNumber);

        returnToMainPage.click();
        productInCart(result.productName())
                .shouldHave(exactText(result.expectedPrice() + " ₽"));
    }
}
