package seleniumAndSelenide.task1_Selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SeleniumTask_1_4_Test {
    int generateNumber = ThreadLocalRandom.current().nextInt(1, 101);
    WebDriver driver;

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8080");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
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
    void verifyingTheDisplayOfItemsInTheShoppingCart() {
        String name = generateText(5);

        driver.findElement(By.cssSelector("a[href=\"/admin\"].btn-outline")).click();
        driver.findElement(By.cssSelector("#username")).sendKeys("admin");
        driver.findElement(By.cssSelector("#password")).sendKeys("secret123");
        driver.findElement(By.cssSelector("button[type=\"submit\"].primary")).click();

        WebElement nameField = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#n-name")));

        nameField.sendKeys(name);

        driver.findElement(By.cssSelector("#n-price")).sendKeys(String.valueOf(generateNumber));
        driver.findElement(By.cssSelector("button#add-btn.btn-add")).click();
        driver.findElement(By.cssSelector("a[href=\"/\"]")).click();
        driver.findElement(By.xpath("(//div[contains(@class, 'product-card')])[last()]//button[@data-action='add-to-cart']")).click();

        By toastLocator = By.cssSelector("div.toast");
        WebElement toast = driver.findElement(toastLocator);
        assertTrue(toast.getText().contains(name + " (1 шт.) добавлен в корзину"));
        driver.navigate().refresh();
        driver.findElement(By.cssSelector("#open-cart-btn")).click();

        By cartItem = By.xpath("//div[contains(@class,'cart-item')][.//b[normalize-space()='" + name + "']]");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
        assertTrue(item.isDisplayed());
    }
}
