package Selenium;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AlzaAddRemoveProductTest {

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
    public void addRemoveProductFlow() throws InterruptedException {

        driver.get("https://www.alza.cz");

        wait.until(d -> ((JavascriptExecutor)d)
                .executeScript("return document.readyState")
                .equals("complete"));

        handleCookies();

        WebElement category = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Domácí a osobní spotřebiče')]/ancestor::a")
        ));
        category.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1[contains(text(),'Domácí a osobní spotřebiče')]")
        ));

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 800);");

        WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Do košíku']/ancestor::button")
        ));

        assertTrue(addToCart.isDisplayed(),
                "Add to cart button should be visible");

        addToCart.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(1));
        driver.switchTo().window(driver.getWindowHandles().iterator().next());

        Thread.sleep(2000);

        driver.get("https://www.alza.cz/Order1.htm");

        wait.until(d -> ((JavascriptExecutor)d)
                .executeScript("return document.readyState")
                .equals("complete"));

        WebElement minus = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'countMinus') or .//svg]")
        ));
        assertTrue(minus.isDisplayed(),
                "Minus button should be visible in cart");
        minus.click();

        Thread.sleep(2000);
    }
}