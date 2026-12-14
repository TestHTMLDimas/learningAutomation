package pageObject.pageObjectTaskOne;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    static public TestConfig CONFIG = TestConfig.INSTANCE;

    static public String name = CONFIG.starterProductName();
    static public Long idProduct;

    static public SelenideElement card = $("div.product-card[data-name='" + name + "']");
    static public SelenideElement cartButton = $("button.btn.btn-cart#open-cart-btn");
    static public SelenideElement adminButton = $("a[href='/admin'].btn-outline");
    static public SelenideElement title = $("#main-title");
    static public SelenideElement itemInCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='" + name + "']]");
    static public SelenideElement removingFromTheCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='" + name + "']]//button[@data-action='remove']");
    static public SelenideElement assertAddedToCart = $("div.toast");

    static public void dragAndDrop(SelenideElement pointOne, SelenideElement pointTwo) {
        pointOne.dragAndDrop(DragAndDropOptions.to(pointTwo));
        assertAddedToCart.shouldHave(text(name + " (1 шт.) добавлен в корзину"));
    }
}

