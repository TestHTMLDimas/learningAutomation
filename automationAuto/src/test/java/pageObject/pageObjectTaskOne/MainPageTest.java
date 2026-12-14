package pageObject.pageObjectTaskOne;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static pageObject.pageObjectTaskOne.MainPage.*;


public class MainPageTest {

    @BeforeEach
    void setup() {
        Configuration.timeout = CONFIG.elementSearchTimeoutMs();
        idProduct = ApiMethods.productCreation(name, CONFIG.starterProductPrice());
        open(CONFIG.uiUrl());
    }

    @AfterEach
    void cleanup() {
        if (idProduct != null) {
            ApiMethods.deleteProduct(idProduct);
        }
    }

    @Test
    void dragAndDropAssert() {
        dragAndDrop(card, cartButton);
    }

    @Test
    void logoDisplay() {
        title.shouldHave(text("🛍 SmartShop"));
    }

    @Test
    void dragAndDropAndRemovingFromTheCart() {
        dragAndDrop(card, cartButton);

        cartButton.click();
        itemInCart.should(visible);

        removingFromTheCart.click();
        itemInCart.shouldNot(visible);
    }

    @Test
    void displayButton() {
        cartButton.shouldHave(text("Корзина"));
        adminButton.shouldHave(text("Администрирование"));
    }
}
