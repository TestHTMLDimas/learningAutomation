package pageObject.pageObjectTaskOne;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.open;

import static pageObject.pageObjectTaskOne.AdminPage.*;
import static pageObject.pageObjectTaskOne.MainPage.CONFIG;


public class adminPageTest {

    @BeforeEach
    void setup() {
        Configuration.timeout = CONFIG.elementSearchTimeoutMs();
        open(CONFIG.uiUrl());
        adminButton.click();
    }

    @Test
    void displayUserName() {
        login.shouldHave(attribute("placeholder", "Username"));
        login.setValue("Username").shouldHave(value("Username"));
    }

    @Test
    void displayPassword() {
        secret.shouldHave(attribute("placeholder", "Password"));
        secret.setValue("Password").shouldHave(value("Password"));
    }

    @Test
    void displaySignIn() {
        signIn.shouldHave(text("Sign in"));
        ;
    }
}
