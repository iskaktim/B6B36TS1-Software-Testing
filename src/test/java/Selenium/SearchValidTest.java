package Selenium;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SearchValidTest {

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
    public void searchValidProduct() throws InterruptedException {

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

        search.sendKeys("iPhone");

        assertEquals("iPhone", search.getAttribute("value"),
                "Search input should contain typed text");

        search.sendKeys(Keys.ENTER);

        List<WebElement> results = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.cssSelector(".browsingitem")
                )
        );

        assertFalse(results.isEmpty(),
                "Search should return at least one product");

        WebElement last = results.get(results.size() - 1);

        assertTrue(last.isDisplayed(),
                "Last product should be displayed before scrolling");

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                last
        );

        Thread.sleep(3000);

        assertTrue(last.isDisplayed(),
                "Last product should still be visible after scrolling");
    }
}