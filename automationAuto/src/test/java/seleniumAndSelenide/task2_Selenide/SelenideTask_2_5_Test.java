package seleniumAndSelenide.task2_Selenide;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.SecureRandom;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelenideTask_2_5_Test {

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
    void addingAnItemCostingMoreThan300Rubles() {
        String name = generateText(5);

        $("a[href='/admin'].btn-outline").click();
        $("#username").setValue("admin");
        $("#password").setValue("secret123");
        $("button[type='submit'].primary").click();
        $("#n-name").setValue(name);
        $("#n-price").setValue(String.valueOf(150));
        $("button#add-btn.btn-add").click();
        $("a[href='/']").click();
        $$("div.product-card").last().$("button[data-action='add-to-cart']").click();
        $$("div.product-card").last().$("button[data-action='add-to-cart']").click();
        $$("div.product-card").last().$("button[data-action='add-to-cart']").click();

        $("#open-cart-btn").click();
        $("#makeOrder").click();

        Alert alert = new WebDriverWait(getWebDriver(), Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());

        assertEquals("[SmartShop]: Денег не хватает! Сумма 450 ₽ превышает лимит 300 ₽.", alert.getText());

        alert.accept();
    }
}
