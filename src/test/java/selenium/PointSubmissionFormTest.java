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
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PointSubmissionFormTest {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String expectedUrl = "http://localhost:3000/";

        wait.until(ExpectedConditions.urlToBe(expectedUrl+"home"));
        driver.findElement(By.className("logout-button")).click();
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        driver.quit();
    }

    @Test
    void testValidDataUpperYForPointSubmissionFormShowsCreatePoint() {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));

        driver.findElement(By.cssSelector("input[name=':r0:'][value='2']")).click();
        WebElement y = driver.findElement(By.cssSelector(".MuiInputBase-input.MuiOutlinedInput-input.css-16wblaj-MuiInputBase-input-MuiOutlinedInput-input"));
        driver.findElement(By.cssSelector("input[name=':r2:'][value='0']")).click();
        y.clear();
        y.sendKeys("5");

        List<WebElement> rowsBefore = driver.findElements(By.cssSelector("tbody tr"));
        int initialRowCount = rowsBefore.size();

        driver.findElement(By.cssSelector("button[type=button]")).click();

        wait.until(ExpectedConditions.numberOfElementsToBe(
                By.cssSelector("tbody tr"),
                initialRowCount + 1
        ));

        List<WebElement> allRows = driver.findElements(By.cssSelector("tbody tr"));
        WebElement lastRow = allRows.get(0);
        String[] lastRowArray = lastRow.getText().split(" ");
        String expectedText = lastRowArray[0]+ " 2 5 0 No";
        assert lastRow.getText().equals(expectedText);
        driver.quit();
    }

    @Test
    void testValidDataLowerYForPointSubmissionFormShowsCreatePoint() {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));

        driver.findElement(By.cssSelector("input[name=':r0:'][value='2']")).click();
        WebElement y = driver.findElement(By.cssSelector(".MuiInputBase-input.MuiOutlinedInput-input.css-16wblaj-MuiInputBase-input-MuiOutlinedInput-input"));
        driver.findElement(By.cssSelector("input[name=':r2:'][value='0']")).click();
        y.clear();
        y.sendKeys("-5");

        List<WebElement> rowsBefore = driver.findElements(By.cssSelector("tbody tr"));
        int initialRowCount = rowsBefore.size();

        driver.findElement(By.cssSelector("button[type=button]")).click();

        wait.until(ExpectedConditions.numberOfElementsToBe(
                By.cssSelector("tbody tr"),
                initialRowCount + 1
        ));

        List<WebElement> allRows = driver.findElements(By.cssSelector("tbody tr"));
        WebElement lastRow = allRows.get(0);
        String[] lastRowArray = lastRow.getText().split(" ");

        String expectedText = lastRowArray[0] +" 2 -5 0 No";
        assert lastRow.getText().equals(expectedText);
        driver.quit();
    }

    @Test
    void testNotSelectedXForPointSubmissionFormShowsErrorMessage() {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));
        WebElement y = driver.findElement(By.cssSelector(".MuiInputBase-input.MuiOutlinedInput-input.css-16wblaj-MuiInputBase-input-MuiOutlinedInput-input"));
        driver.findElement(By.cssSelector("input[name=':r2:'][value='0']")).click();
        y.clear();
        y.sendKeys("5");

        List<WebElement> rowsBefore = driver.findElements(By.cssSelector("tbody tr"));
        int initialRowCount = rowsBefore.size();

        driver.findElement(By.cssSelector("button[type=button]")).click();
        List<WebElement> allRows = driver.findElements(By.cssSelector("tbody tr"));
        int finalRowCount = allRows.size();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup")));
        assertTrue(errorMessage.isDisplayed());
        assertEquals(initialRowCount, finalRowCount);
        driver.quit();
    }

    @Test
    void testInvalidUpperBoundYForPointSubmissionFormShowsErrorMessage() {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));
        WebElement y = driver.findElement(By.cssSelector(".MuiInputBase-input.MuiOutlinedInput-input.css-16wblaj-MuiInputBase-input-MuiOutlinedInput-input"));
        driver.findElement(By.cssSelector("input[name=':r2:'][value='0']")).click();
        y.clear();
        y.sendKeys("5.01");
        driver.findElement(By.cssSelector("input[name=':r0:'][value='2']")).click();

        List<WebElement> rowsBefore = driver.findElements(By.cssSelector("tbody tr"));
        int initialRowCount = rowsBefore.size();

        driver.findElement(By.cssSelector("button[type=button]")).click();
        List<WebElement> allRows = driver.findElements(By.cssSelector("tbody tr"));
        int finalRowCount = allRows.size();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup")));
        assertTrue(errorMessage.isDisplayed());
        assertEquals(initialRowCount, finalRowCount);
        driver.quit();
    }

    @Test
    void testInvalidLowerBoundYForPointSubmissionFormShowsErrorMessage() {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));
        WebElement y = driver.findElement(By.cssSelector(".MuiInputBase-input.MuiOutlinedInput-input.css-16wblaj-MuiInputBase-input-MuiOutlinedInput-input"));
        driver.findElement(By.cssSelector("input[name=':r2:'][value='0']")).click();
        y.clear();
        y.sendKeys("-5.01");
        driver.findElement(By.cssSelector("input[name=':r0:'][value='2']")).click();

        List<WebElement> rowsBefore = driver.findElements(By.cssSelector("tbody tr"));
        int initialRowCount = rowsBefore.size();

        driver.findElement(By.cssSelector("button[type=button]")).click();
        List<WebElement> allRows = driver.findElements(By.cssSelector("tbody tr"));
        int finalRowCount = allRows.size();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup")));
        assertTrue(errorMessage.isDisplayed());
        assertEquals(initialRowCount, finalRowCount);
        driver.quit();
    }

    @Test
    void testInvalidRForPointSubmissionFormShowsErrorMessage() {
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
        username.sendKeys("PointSubmissionAdmin");
        password.sendKeys("admin");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlToBe("http://localhost:3000/home"));
        driver.findElement(By.cssSelector("input[name=':r0:'][value='2']")).click();
        WebElement y = driver.findElement(By.cssSelector(".MuiInputBase-input.MuiOutlinedInput-input.css-16wblaj-MuiInputBase-input-MuiOutlinedInput-input"));
        y.clear();
        y.sendKeys("-5");
        List<WebElement> rowsBefore = driver.findElements(By.cssSelector("tbody tr"));
        int initialRowCount = rowsBefore.size();

        driver.findElement(By.cssSelector("button[type=button]")).click();
        List<WebElement> allRows = driver.findElements(By.cssSelector("tbody tr"));
        int finalRowCount = allRows.size();
        WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error-popup")));
        assertTrue(errorMessage.isDisplayed());
        assertEquals(initialRowCount, finalRowCount);
        driver.quit();
    }



}
