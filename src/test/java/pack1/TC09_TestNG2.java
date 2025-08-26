package pack1;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TC09_TestNG2 {

    WebDriver driver;

    @Test(dataProvider="logindata")
    public void f(String username, String password) {
        System.out.println("This is the test");

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebElement uname = driver.findElement(By.name("username"));

        if(uname.isDisplayed()) {
            uname.sendKeys(username);
            System.out.println("Get placeholder:" + uname.getAttribute("placeholder"));
        } else {
            System.out.println("Username is not displayed");
        }

        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("username")).sendKeys(Keys.ENTER);
    }

    @Parameters("browser")
    @BeforeMethod
    public void beforeMethod(String brow) {
        System.out.println("This is Before Method");

        if(brow.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if(brow.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        } else if(brow.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("This is After Method");
        driver.quit();
    }

    @DataProvider
    public Object[][] logindata() {
        return new Object[][] {
            {"Admin", "admin123"},
            {"pooja", "welcome"}
        };
    }
}
