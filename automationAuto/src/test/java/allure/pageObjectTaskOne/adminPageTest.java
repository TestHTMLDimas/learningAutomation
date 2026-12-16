package allure.pageObjectTaskOne;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static allure.pageObjectTaskOne.AdminPage.*;
import static allure.pageObjectTaskOne.MainPage.CONFIG;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.open;

@DisplayName("Тесты формы авторизации")
public class adminPageTest {

    @BeforeEach
    void setup() {
        Configuration.timeout = CONFIG.elementSearchTimeoutMs();
        open(CONFIG.uiUrl());
        adminButton.click();
    }

    @Test
    @DisplayName("Наличие placeholder = Username и ввод значения  = Username")
    void displayUserName() {
        login.shouldHave(attribute("placeholder", "Username"));
        login.setValue("Username").shouldHave(value("Username"));
    }

    @Test
    @DisplayName("Наличие placeholder = Password и ввод значения  = Password")
    void displayPassword() {
        secret.shouldHave(attribute("placeholder", "Password"));
        secret.setValue("Password").shouldHave(value("Password"));
    }

    @Test
    @DisplayName("Наличие навания у кнопки авторизации")
    void displaySignIn() {
        signIn.shouldHave(text("Sign in"));
    }
}
