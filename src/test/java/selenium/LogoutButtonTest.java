package selenium;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutButtonTest {
    private static WebDriver driver;

    @BeforeAll
    static void setUpOnce() {
        System.setProperty("webdriver.edge.driver", "D:\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");
        driver = new EdgeDriver(options);

        driver.get("http://localhost:3000/");
        driver.findElement(By.id("sign-up")).click();

        WebElement username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("LogoutAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String expectedUrl = "http://localhost:3000/";

        wait.until(ExpectedConditions.urlToBe(expectedUrl+"home"));
        driver.quit();
    }

    @Test
    void testCorrectLogout() {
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
        username.sendKeys("LogoutAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String expectedUrl = "http://localhost:3000/home";

        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        driver.findElement(By.className("logout-button")).click();
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/"));

        Assertions.assertEquals("http://localhost:3000/", driver.getCurrentUrl());
        driver.quit();
    }

}
