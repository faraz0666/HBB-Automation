import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class HBBTest {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testFlow() {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        List<WebElement> items = driver.findElements(By.className("inventory_item_name"));

        for (WebElement item : items) {
            System.out.println(item.getText());
        }

// 🔥 Replace validation here
        List<String> expectedPlans = List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light"
        );

        for (String expected : expectedPlans) {
            boolean found = items.stream()
                    .anyMatch(i -> i.getText().contains(expected));

            Assert.assertTrue(found, "Missing plan: " + expected);
        }
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(5000); // 5 sec rukega
        driver.quit();
    }
}