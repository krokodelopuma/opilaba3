package selenium;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

//@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AuthorizationFormTest {
    private static WebDriver driver;
    @BeforeAll
    static void setUpOnce() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        // 2. Настройки EdgeOptions
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        //options.setBinary("D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");


        driver = new EdgeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://localhost:3000/");
        driver.findElement(By.id("sign-up")).click();

        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("AuthorizationAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedUrl = "http://localhost:3000/";

        wait.until(ExpectedConditions.urlToBe(expectedUrl+"home"));

        driver.quit();
    }

    @Test
    void testValidDataForAuthorizationFormRedirectToMain() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        //options.setBinary("D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        driver = new EdgeDriver(options);
        driver.get("http://localhost:3000/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        password.clear();
        username.clear();
        password.sendKeys("admin");
        username.sendKeys("AuthorizationAdmin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));
        Assertions.assertEquals("http://localhost:3000/home", driver.getCurrentUrl());
        driver.quit();
    }

    @Test
    void testInvalidNameForAuthorizationFormShowsErrorMessage() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        driver = new EdgeDriver(options);

        driver.get("http://localhost:3000/");
        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("error-popup"))
        );

        Assertions.assertEquals("Login failed", errorMessage.getText());
        driver.quit();

    }

    @Test
    void testInvalidPasswordForAuthorizationFormShowsErrorMessage() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        driver = new EdgeDriver(options);

        driver.get("http://localhost:3000/");
        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("AuthorizationAdmin");
        password.sendKeys("");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("error-popup"))
        );

        Assertions.assertEquals("Login failed", errorMessage.getText());
        driver.quit();

    }

    @Test
    void testInvalidDataForAuthorizationFormShowsErrorMessage() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        driver = new EdgeDriver(options);

        driver.get("http://localhost:3000/");
        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("");
        password.sendKeys("");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("error-popup"))
        );

        Assertions.assertEquals("Login failed", errorMessage.getText());
        driver.quit();
    }

    @Test
    void testInvalidAccountForAuthorizationFormShowsErrorMessage() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        driver = new EdgeDriver(options);

        driver.get("http://localhost:3000/");
        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("InvalidUser");
        password.sendKeys("InvalidPassword");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("error-popup"))
        );

        Assertions.assertEquals("Login failed", errorMessage.getText());
        driver.quit();
    }

}
