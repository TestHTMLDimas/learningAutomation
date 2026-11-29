package seleniumAndSelenide.task3_Selenide;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.SecureRandom;
import java.util.concurrent.ThreadLocalRandom;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SelenideTask_3_2_Test {
    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);

    @BeforeEach
    void setup() {
        Selenide.open("http://localhost:8080");
    }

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

    @Test
    void verifyingCountPrice() {

        String name = generateText(5);

        Integer totalCost = generateNumber * 3;

        $("a[href='/admin'].btn-outline").click();
        $("#username").setValue("admin");
        $("#password").setValue("secret123");
        $("button[type='submit'].primary").click();
        $("#n-name").setValue(name);
        $("#n-price").setValue(String.valueOf(generateNumber));
        $("button#add-btn.btn-add").click();
        $("a[href='/']").click();
        $$("div.product-card").last().$("button[data-action='add-to-cart']").click();
        $$("div.product-card").last().$("button[data-action='add-to-cart']").click();
        $$("div.product-card").last().$("button[data-action='add-to-cart']").click();
        $("#open-cart-btn").click();
        $("#total-price").shouldHave(exactText(String.valueOf(totalCost)));
    }
}
