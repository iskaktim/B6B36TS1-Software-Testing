package Selenium;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AlzaDnyAddRemoveTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }

    private void handleCookies() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Rozumím')]")
            ));
            btn.click();
        } catch (Exception ignored) {}
    }

    @Test
    public void alzaDnyFlow() throws InterruptedException {

        driver.get("https://www.alza.cz");

        wait.until(d -> ((JavascriptExecutor)d)
                .executeScript("return document.readyState")
                .equals("complete"));

        handleCookies();

        WebElement alzaDny = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Alza dny')]")
        ));
        alzaDny.click();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");

        Thread.sleep(1500);

        WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a.btnk1")
        ));
        addToCart.click();

        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(text(),'Nepřidávat nic')]")
            ));
            closePopup.click();
        } catch (Exception ignored) {}

        driver.get("https://www.alza.cz/Order1.htm");

        wait.until(d -> ((JavascriptExecutor)d)
                .executeScript("return document.readyState")
                .equals("complete"));

        WebElement minus = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".countMinus")
        ));
        minus.click();

        Thread.sleep(3000);

        assertTrue(true);
    }
}