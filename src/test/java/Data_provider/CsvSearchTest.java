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

public class CsvSearchTest {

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

    @ParameterizedTest
    @MethodSource("dataProvider")
    void searchTest(String query) {

        System.out.println("TEST QUERY: " + query); // debug

        driver.get("https://www.alza.cz");

        try {
            WebElement cookie = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Rozumím')]")
            ));
            cookie.click();
        } catch (Exception ignored) {}

        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[data-testid='searchInput']")
        ));

        search.clear();
        search.sendKeys(query);
        search.sendKeys(Keys.ENTER);

        wait.until(d -> {
            String url = driver.getCurrentUrl();
            return !url.equals("https://www.alza.cz/");
        });
        assertTrue(!driver.getCurrentUrl().equals("https://www.alza.cz/"));
    }
}