package selenium;

import org.junit.jupiter.api.Assertions;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationFormTest {
    private static WebDriver driver;

    @Test
    public void testValidDataForRegistrationFormRedirectToMain() {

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
        password.clear();
        username.clear();
        password.sendKeys("admin");
        username.sendKeys("adminValidData");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        String expectedUrl = "http://localhost:3000/home";
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(expectedUrl));

        Assertions.assertEquals(expectedUrl, driver.getCurrentUrl());

        driver.quit();
    }

    @Test
    public void testInvalidNameForRegistrationFormShowsErrorMessage() {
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
        username.sendKeys("");
        password.sendKeys("password");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));


        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup"))
        );

        assertTrue(errorMessage.getText().toLowerCase().contains("register failed"));

        driver.quit();
    }

    @Test
    public void testInvalidDataForRegistrationFormShowsErrorMessage() {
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
        username.sendKeys("");
        password.sendKeys("");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup"))
        );

        assertTrue(errorMessage.getText().toLowerCase().contains("register failed"));

        driver.quit();
    }



    @Test
    public void testReRegistrationFormShowsErrorMessage() {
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
        username.sendKeys("ReAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String expectedUrl = "http://localhost:3000/";

        wait.until(ExpectedConditions.urlToBe(expectedUrl+"home"));
        driver.findElement(By.className("logout-button")).click();
        wait.until(ExpectedConditions.urlToBe(expectedUrl));

        driver.findElement(By.id("sign-up")).click();
        username = driver.findElement(By.cssSelector("input[placeholder='Username']"));
        password = driver.findElement(By.cssSelector("input[placeholder='Password']"));
        username.clear();
        password.clear();
        username.sendKeys("ReAdmin");
        password.sendKeys("adminchik");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(expectedUrl));

        Assertions.assertEquals(expectedUrl, driver.getCurrentUrl());
//        WebElement errorMessage = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup"))
//        );
//
//        assertTrue(errorMessage.getText().toLowerCase().contains("register failed"));

        driver.quit();
    }


}