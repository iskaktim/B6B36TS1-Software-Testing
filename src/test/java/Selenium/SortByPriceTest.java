package Selenium;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

public class SortByPriceTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUpClass() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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
    public void legoSortAndScroll() throws InterruptedException {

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

        search.sendKeys("lego");

        assertEquals("lego", search.getAttribute("value"),
                "Search input should contain typed text");

        search.sendKeys(Keys.ENTER);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i < 5; i++) {
            js.executeScript("window.scrollBy(0, 400)");
            Thread.sleep(300);
        }

        WebElement sort = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-sort-name='PriceAscending']")
        ));

        assertTrue(sort.isDisplayed(),
                "Price ascending sort button should be visible");

        sort.click();

        Thread.sleep(2000);

        for (int i = 0; i < 8; i++) {
            js.executeScript("window.scrollBy(0, 400)");
            Thread.sleep(300);
        }

        Thread.sleep(3000);
    }
}