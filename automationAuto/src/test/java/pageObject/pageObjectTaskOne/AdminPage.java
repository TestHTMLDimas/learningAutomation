package pageObject.pageObjectTaskOne;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class AdminPage {

    static public SelenideElement login = $("#username");
    static public SelenideElement secret = $("#password");
    static public SelenideElement adminButton = $("a[href='/admin'].btn-outline");
    static public SelenideElement signIn = $("button[type='submit'].primary");
}

