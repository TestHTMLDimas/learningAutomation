package projectConfiguration;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import projectConfiguration.api.ApiMethods;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

public class DragAndDropTest {

    private static final TestConfig CONFIG = TestConfig.INSTANCE;

    private final String name = CONFIG.starterProductName();
    private Long idProduct;

    private final SelenideElement card = $("div.product-card[data-name='" + name + "']");
    private final SelenideElement cartButton = $("button.btn.btn-cart#open-cart-btn");
    private final SelenideElement itemInCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='" + name + "']]");
    private final SelenideElement removingFromTheCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='" + name + "']]//button[@data-action='remove']");
    private final SelenideElement assertAddedToCart = $("div.toast");

    @BeforeAll
    static void printConfig() {
        System.out.println("=== Test configuration ===");
        System.out.println("UI URL: " + CONFIG.uiUrl());
        System.out.println("API URL: " + CONFIG.apiUrl());
        System.out.println("Element search timeout: "
                + CONFIG.elementSearchTimeoutMs() + " ms");
        System.out.println("Logging mode: " + CONFIG.loggingMode());
        System.out.println("Starter product name: "
                + CONFIG.starterProductName());
        System.out.println("Starter product price: "
                + CONFIG.starterProductPrice());
        System.out.println("==========================");

    }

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
    void dragAndDrop() {
        card.dragAndDrop(DragAndDropOptions.to(cartButton));

        assertAddedToCart.shouldHave(text(name + " (1 шт.) добавлен в корзину"));
    }

    @Test
    void dragAndDropAndRemovingFromTheCart() {
        card.dragAndDrop(DragAndDropOptions.to(cartButton));

        assertAddedToCart.shouldHave(text(name + " (1 шт.) добавлен в корзину"));

        cartButton.click();
        itemInCart.should(visible);

        removingFromTheCart.click();
        itemInCart.shouldNot(visible);
    }
}

