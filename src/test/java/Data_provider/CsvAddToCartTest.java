package Data_provider;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CsvAddToCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    static Stream<String> dataProvider() throws Exception {
        return Files.lines(Paths.get("src/test/java/Data_provider/searchData.csv"))
                .skip(1)
                .map(String::trim)
                .filter(line -> !line.isEmpty());
    }

    private void handleCookies() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Rozumím')]")
            ));
            btn.click();
        } catch (Exception ignored) {}
    }

    @ParameterizedTest
    @MethodSource("dataProvider")
    void addToCartAndIncrease(String query) throws InterruptedException {

        driver.get("https://www.alza.cz");

        handleCookies();

        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-testid='searchInput']")
        ));

        search.sendKeys(query);
        search.sendKeys(Keys.ENTER);
        wait.until(d -> !driver.getCurrentUrl().equals("https://www.alza.cz/"));

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");

        By productLocator = By.xpath("(//a[contains(@href,'.htm') and contains(@class,'name')])[1]");
        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(productLocator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", firstProduct
        );

        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-testid='buy-button-button']")
        ));
        addBtn.click();

        try {
            WebElement skip = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(text(),'Nepřidávat nic')]")
            ));
            skip.click();
        } catch (Exception ignored) {}

        driver.get("https://www.alza.cz/Order1.htm");

        wait.until(d -> ((JavascriptExecutor)d)
                .executeScript("return document.readyState")
                .equals("complete"));

        By plusLocator = By.cssSelector(".countPlus");

        wait.until(ExpectedConditions.elementToBeClickable(plusLocator)).click();

        WebElement plus = wait.until(ExpectedConditions.visibilityOfElementLocated(plusLocator));

        assertTrue(plus.isDisplayed());
    }
}