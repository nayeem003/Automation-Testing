package pack1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class Lab5 {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://tutorialsninja.com/demo/index.php?");

        System.out.println("Title is : " + driver.getTitle());

        // Part 1: Navigate to Register page
        driver.findElement(By.linkText("My Account")).click();
        driver.findElement(By.linkText("Register")).click();

        String expectedHeading = "Register Account";
        WebElement heading = driver.findElement(By.xpath("//h1[text()='Register Account']"));
        String actualHeading = heading.getText();
        System.out.println("Heading verified: " + actualHeading);

        // Part 2: Personal Details
        driver.findElement(By.id("input-firstname")).sendKeys("NayeemTest");
        driver.findElement(By.id("input-lastname")).sendKeys("Laheji");
        driver.findElement(By.id("input-email")).sendKeys("nayeemtest@example.com");
        driver.findElement(By.id("input-telephone")).sendKeys("9876543210");

        // Part 3: Password
        driver.findElement(By.id("input-password")).sendKeys("Test@1234");
        driver.findElement(By.id("input-confirm")).sendKeys("Test@1234");

        // Part 4: Newsletter & Privacy Policy
        driver.findElement(By.xpath("//input[@name='newsletter' and @value='1']")).click();
        driver.findElement(By.name("agree")).click();

        // Click Continue to submit
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        // Verify account creation
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Your Account Has Been Created!']")));
        System.out.println("Account creation verified.");

        // Click Continue to account page
        driver.findElement(By.xpath("//a[text()='Continue']")).click();

        // Navigate to 'Order History' under 'My Orders'
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Order History")));
        driver.findElement(By.linkText("Order History")).click();

        WebElement orderHeading = driver.findElement(By.xpath("//h1[text()='Order History']"));
        System.out.println("Navigated to: " + orderHeading.getText());

        
        driver.quit();
    }
}
