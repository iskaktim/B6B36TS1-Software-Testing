package Selenium;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AddToCartTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUpClass() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterAll
    public static void tearDownClass() {
        if (driver != null) driver.quit();
    }

    private void handleCookieBanner() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Rozumím')]")
            ));
            btn.click();
        } catch (Exception ignored) {}
    }

    @Test
    public void openProductAndAddToCart() throws InterruptedException {

        driver.get("https://www.alza.cz");

        wait.until(d -> ((JavascriptExecutor)d)
                .executeScript("return document.readyState")
                .equals("complete"));

        handleCookieBanner();

        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-testid='searchInput']")
        ));

        assertTrue(search.isDisplayed(),
                "Search input should be visible");

        search.sendKeys("nintendo");
        search.sendKeys(Keys.ENTER);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement firstProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".browsingitem")
        ));

        assertTrue(firstProduct.isDisplayed(),
                "First product should be visible");

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", firstProduct
        );

        Thread.sleep(1000);

        firstProduct = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".browsingitem a")
        ));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", firstProduct
        );

        Thread.sleep(1000);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", firstProduct
        );

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("button[data-testid='buy-button-button']")
        ));

        WebElement buyButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-testid='buy-button-button']")
        ));

        assertTrue(buyButton.isDisplayed(),
                "Buy button should be visible");

        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", buyButton);
        Thread.sleep(1000);

        buyButton.click();

        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Zboží přidáno do košíku')]")
        ));

        assertTrue(popup.isDisplayed());

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Pokračovat do košíku')]")
        ));

        continueBtn.click();

        WebElement continueOrder = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@class,'js-button-order-continue')]")
        ));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", continueOrder
        );

        WebElement skipBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Nepřidávat nic')]")
        ));

        skipBtn.click();

        wait.until(ExpectedConditions.urlContains("Order"));

        Thread.sleep(3000);
    }
}