package pageObject.pageObjectTaskTwo;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static pageObject.pageObjectTaskOne.MainPage.CONFIG;
import static pageObject.pageObjectTaskTwo.MainPage.*;

public class Task_2_Test {
    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);
    String name = generateText(5);

    @BeforeEach
    void setup() {
        Configuration.timeout = CONFIG.elementSearchTimeoutMs();
        open(CONFIG.uiUrl());
        authorization();
    }

    @AfterEach
    void closeBrowser() {
        Selenide.closeWebDriver();
    }

    @Test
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
    void task_2_3_notificationOfProductAddition() {
        String name = generateText(5);

        productName.setValue(name);
        productPrice.setValue(String.valueOf(generateNumber));
        buttonAddProduct .click();
        popUp.shouldHave(exactText("Товар успешно добавлен!"));
    }

    @Test
    void task_2_4_productEditing() {
        MainPage adminPage = page(MainPage.class);

        MainPage.ProductUpdateResult result =
                adminPage.updateFirstProductPrice(generateNumber);

        returnToMainPage.click();
        productInCart(result.productName())
                .shouldHave(exactText(result.expectedPrice() + " ₽"));
    }
}
