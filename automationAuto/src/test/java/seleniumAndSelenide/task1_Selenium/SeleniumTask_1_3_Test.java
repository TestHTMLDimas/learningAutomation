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

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SeleniumTask_1_3_Test {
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
    void authorizationAttemptWithAnIncorrectUsernameAndPassword() {

        String generateName = generateText(5);

        driver.findElement(By.cssSelector("a[href=\"/admin\"].btn-outline")).click();
        driver.findElement(By.cssSelector("#username")).sendKeys(generateName);
        driver.findElement(By.cssSelector("#password")).sendKeys(generateName);
        driver.findElement(By.cssSelector("button[type=\"submit\"].primary")).click();
        By alertLocator = By.cssSelector("div.alert.alert-danger[role='alert']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(alertLocator));

        assertEquals("Неверные учетные данные пользователя", alert.getText().trim());
    }
}
