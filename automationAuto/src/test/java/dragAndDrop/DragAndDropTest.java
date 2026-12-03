package dragAndDrop;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.SecureRandom;
import java.util.concurrent.ThreadLocalRandom;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static seleniumAndSelenide.api.ApiMethods.productCreation;

public class DragAndDropTest {

    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);
    String name = generateText(5);
    Long idProduct;

    SelenideElement card = $("div.product-card[data-name=" + name + "]");
    SelenideElement cartButton = $("button.btn.btn-cart#open-cart-btn");
    SelenideElement itemInCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='" + name + "']]");
    SelenideElement removingFromTheCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='" + name + "']]//button[@data-action='remove']");
    SelenideElement assertAddedToCart = $("div.toast");
    
    private static final String CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final SecureRandom RANDOM = new SecureRandom();

    static String generateText(int length) {
        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            result.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
        }
        return result.toString();
    }

    @BeforeEach
    void setup() {
        idProduct = Long.valueOf(productCreation(name, generateNumber));
        Selenide.open("http://localhost:8080");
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

        itemInCart.should(exist);

        removingFromTheCart.click();

        itemInCart.shouldNot(exist);
    }
}
