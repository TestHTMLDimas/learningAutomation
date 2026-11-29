package seleniumAndSelenide.task3_Selenide;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.*;

public class SelenideTask_3_4_Test {
    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);

    @BeforeEach
    void setup() {
        Selenide.open("http://localhost:8080");
    }

    @Test
    void productEditing() {

        $("a[href='/admin'].btn-outline").click();
        $("#username").setValue("admin");
        $("#password").setValue("secret123");
        $("button[type='submit'].primary").click();

        SelenideElement firstRow = $$("tbody tr").first();
        String productName = firstRow.$("input[type='text']").getValue();

        String expectedPrice = String.valueOf(generateNumber);

        firstRow.$("input[type='number']").setValue(expectedPrice);
        firstRow.$("button[data-action='update']").click();

        $("a[href='/']").click();

        String expectedDisplayedPrice = expectedPrice + " ₽";
        $(".product-card[data-name='" + productName + "'] > div:not(.qty-controls)").shouldHave(exactText(expectedDisplayedPrice));
    }
}
