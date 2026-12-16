package allure.pageObjectTaskOne;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    public static final TestConfig CONFIG = TestConfig.INSTANCE;
    public static final String name = CONFIG.starterProductName();
    public static Long idProduct;

    public static final SelenideElement card = $("div.product-card[data-name='" + name + "']");
    public static final SelenideElement cartButton = $("button.btn.btn-cart#open-cart-btn");
    public static final SelenideElement adminButton = $("a[href='/admin'].btn-outline");
    public static final SelenideElement title = $("#main-title");
    public static final SelenideElement itemInCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='"
                    + name + "']]");
    public static final SelenideElement removingFromTheCart = $x("//div[contains(@class, 'cart-item')][.//b[normalize-space()='"
                    + name + "']]//button[@data-action='remove']");
    public static final SelenideElement addedToCartToast = $("div.toast");

    @Step("Открыть главную страницу магазина")
    public static void openShop() {
        open(CONFIG.uiUrl());
    }

    @Step("Добавить товар «{name}» в корзину перетаскиванием")
    public static void addProductToCart() {
        card.dragAndDrop(DragAndDropOptions.to(cartButton));
        checkAddedToCartToast();
    }

    @Step("Проверить уведомление о добавлении товара в корзину")
    public static void checkAddedToCartToast() {
        addedToCartToast.shouldHave(text(name + " (1 шт.) добавлен в корзину"));
    }

    @Step("Открыть корзину")
    public static void openCart() {
        cartButton.click();
    }

    @Step("Проверить, что товар отображается в корзине")
    public static void checkProductIsInCart() {
        itemInCart.shouldBe(visible);
    }

    @Step("Удалить товар из корзины")
    public static void removeProductFromCart() {
        removingFromTheCart.click();
    }

    @Step("Проверить, что товар отсутствует в корзине")
    public static void checkProductIsNotInCart() {
        itemInCart.shouldNotBe(visible);
    }

    @Step("Проверить заголовок главной страницы")
    public static void checkLogo() {
        title.shouldHave(text("🛍 SmartShop"));
    }

    @Step("Проверить подпись кнопки корзины")
    public static void checkCartButton() {
        cartButton.shouldHave(text("Корзина"));
    }

    @Step("Проверить подпись кнопки администрирования")
    public static void checkAdminButton() {
        adminButton.shouldHave(text("Администрирование"));
    }


}

