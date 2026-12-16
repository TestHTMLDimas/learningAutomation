package allure.pageObjectTaskTwo;

import allure.pageObjectTaskOne.TestConfig;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.security.SecureRandom;

import static allure.pageObjectTaskOne.AdminPage.login;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;



public class MainPage {

    static public TestConfig CONFIG = TestConfig.INSTANCE;

    static public String name = CONFIG.starterProductName();

    public static String CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    public static SecureRandom RANDOM = new SecureRandom();

    static String generateText(int length) {
        StringBuilder result = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            result.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
        }
        return result.toString();
    }

    static public SelenideElement productName = $("#n-name");
    static public SelenideElement productPrice = $("#n-price");
    static public SelenideElement buttonAddProduct = $("button#add-btn.btn-add");
    static public SelenideElement returnToMainPage = $("a[href='/']");
    static public SelenideElement lastCard = $$("div.product-card").last().$("button[data-action='add-to-cart']");
    static public SelenideElement popUp = $("div.toast");
    static public SelenideElement buttonCard = $("#open-cart-btn");
    static public SelenideElement buttonPlaceAnOrder = $("#makeOrder");
    static public SelenideElement popUpCollection = $x("//div[contains(concat(' ', normalize-space(@class)," +
            " ' '), ' toast ') and normalize-space(.)='Заказ принят в обработку!']");
    static public SelenideElement card = $("div.product-card[data-name='" + name + "']");
    static public SelenideElement adminButton = $("a[href='/admin'].btn-outline");
    static public SelenideElement secret = $("#password");
    static public SelenideElement signIn = $("button[type='submit'].primary");
    static public SelenideElement totalPrice = $("#total-price");

    private static final String PRODUCT_NAME_INPUT = "input[type='text']";
    private static final String PRODUCT_PRICE_INPUT = "input[type='number']";
    private static final String UPDATE_BUTTON = "button[data-action='update']";
    private static final String GET_ELEMENT = "tbody tr";
    private static final String PRODUCT_CARD = ".product-card";
    private static final String DATA_NAME = "data-name";
    private static final String PRICE = "div:not(.qty-controls)";

    static public void authorization() {
        adminButton.click();
        login.setValue("admin");
        secret.setValue("secret123");
        signIn.click();
    }

    @Step("Многократный клик по кнопке с колличеством {countClick}")
    static public void manyClick(Integer countClick) {
        for (int i = 0; i < countClick; i++) {
            lastCard.click();
        }
    }

    public record ProductUpdateResult(String productName, String expectedPrice) {
    }

    public static class ProductRow {

        private final SelenideElement row;

        public ProductRow(SelenideElement row) {
            this.row = row;
        }

        public String getProductName() {
            return row.$(PRODUCT_NAME_INPUT).getValue();
        }

        public void setPrice(String price) {
            row.$(PRODUCT_PRICE_INPUT).setValue(price);
        }

        public void save() {
            row.$(UPDATE_BUTTON).click();
        }
    }

    @Step("Обновление первого товара")
    public ProductUpdateResult updateFirstProductPrice(int generateNumber) {

        SelenideElement firstRowElement = $$(GET_ELEMENT).first();
        ProductRow firstRow = new ProductRow(firstRowElement);

        String productName = firstRow.getProductName();
        String expectedPrice = String.valueOf(generateNumber);

        firstRow.setPrice(expectedPrice);
        firstRow.save();

        return new ProductUpdateResult(productName, expectedPrice);
    }

    @Step("Проверка изменения цены товара  с название {productName}")
    public static SelenideElement productInCart(String productName) {
        return $$(PRODUCT_CARD).find(attribute(DATA_NAME, productName))
                .$(PRICE);
    }
}

