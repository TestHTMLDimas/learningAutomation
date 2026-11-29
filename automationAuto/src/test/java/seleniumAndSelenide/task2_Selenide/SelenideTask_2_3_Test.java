package seleniumAndSelenide.task2_Selenide;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.SecureRandom;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class SelenideTask_2_3_Test {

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
    void authorizationAttemptWithAnIncorrectUsernameAndPassword() {
        String generateName = generateText(5);

        $("a[href='/admin'].btn-outline").click();
        $("#username").setValue(generateName);
        $("#password").setValue(generateName);
        $("button[type='submit'].primary").click();
        $("div.alert.alert-danger[role='alert']").shouldHave(exactText("Неверные учетные данные пользователя"));
    }
}
