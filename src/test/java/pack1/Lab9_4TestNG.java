package pack1;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.Assert;

public class Lab9_4TestNG {
    WebDriver driver;

    @Test(dataProvider = "dp")
    public void f(Integer n, String s) {
        driver.get("https://tutorialsninja.com/demo/index.php?");
        driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[1]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[1]/div/div/ul/li[2]/a")).click();
        driver.findElement(By.id("input-limit")).click();
        driver.findElement(By.xpath("//*[@id=\"input-sort\"]/option[2]")).click();
        driver.findElement(By.xpath("//*[@id=\"content\"]/div[2]/div/div/div[2]/div[2]/button[1]/i")).click();

        WebElement msg = driver.findElement(By.xpath("//*[@id=\"product-category\"]/div[1]"));
        if (msg.getText().contains("Success: You have added iMac to your shopping cart!")) {
            Assert.assertTrue(true, "Success: You have added iMac to your shopping cart!");
        } else {
            Assert.assertFalse(false);
        }

        WebElement input = driver.findElement(By.xpath("//*[@id=\"search\"]/input"));
        input.sendKeys("Mobile");
        input.clear();
        driver.findElement(By.xpath("//*[@id=\"search\"]/span/button")).click();
        driver.findElement(By.xpath("//*[@id=\"description\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"button-search\"]")).click();
    }

    @BeforeMethod
    @Parameters("browser")
    public void beforeMethod(String browser) {
        System.out.println("Launching browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("ie")) {
            WebDriverManager.iedriver().setup();
            driver = new InternetExplorerDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Closing browser");
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider
    public Object[][] dp() {
        return new Object[][] {
            new Object[] { 1, "a" },
            new Object[] { 2, "b" },
        };
    }
}
