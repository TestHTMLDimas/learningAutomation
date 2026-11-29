package seleniumAndSelenide.task3_Selenide;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static seleniumAndSelenide.api.ApiMethods.deleteProduct;
import static seleniumAndSelenide.api.ApiMethods.productCreation;

public class SelenideTask_3_6_Test {

    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);
    String name = generateText(5);
    Long idProduct;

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

    @AfterEach
    void delete() {
        deleteProduct(idProduct);
    }

    @Test
    void generatingAndDeletedTestDataThroughApi() {
        $(".product-card[data-name='" + name + "']").$("button[data-action='add-to-cart']").shouldBe(enabled, Duration.ofSeconds(5))
                .click();

        $("div.toast").shouldHave(text(name + " (1 шт.) добавлен в корзину"));
    }
}
