package pack1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class REG_EndToEnd_05 {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void verifyPersistentCartBetweenSessions() {

        // 1. Log in
        driver.get("https://automationexercise.com/");
        driver.findElement(By.xpath("//a[@href='/login']")).click();
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("virat0018@gmail.com");
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("virat");
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        WebElement loggedIn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logged in as')]")));
        Assert.assertTrue(loggedIn.isDisplayed(), "Login failed!");
        System.out.println("✅ Logged in successfully");

        // 2. Add an item to the cart
        driver.findElement(By.xpath("//a[@href='/products']")).click();
        WebElement firstAddToCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[contains(text(),'Add to cart')])[1]")));
        js.executeScript("arguments[0].scrollIntoView(true);", firstAddToCart);
        js.executeScript("arguments[0].click();", firstAddToCart);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Continue Shopping']"))).click();
        System.out.println("✅ Item added to cart");

        // 3. Log out
        driver.findElement(By.xpath("//a[@href='/logout']")).click();
        System.out.println("✅ Logged out successfully");

        // 4. Log back in
        driver.findElement(By.xpath("//a[@href='/login']")).click();
        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("virat0018@gmail.com");
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("virat");
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        loggedIn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logged in as')]")));
        Assert.assertTrue(loggedIn.isDisplayed(), "Re-login failed!");
        System.out.println("✅ Logged back in successfully");

        // 5. Go to Cart
        WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/view_cart']")));
        js.executeScript("arguments[0].click();", cartBtn);

        WebElement cartItem = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[@class='cart_description']")));
        Assert.assertTrue(cartItem.isDisplayed(), "Cart is empty after re-login!");
        System.out.println("✅ Item is still in cart");

        // 6. Complete checkout
        WebElement proceedToCheckout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Proceed To Checkout')]")));
        js.executeScript("arguments[0].click();", proceedToCheckout);

        // Fill payment details
        WebElement placeOrder = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Place Order')]")));
        js.executeScript("arguments[0].scrollIntoView(true);", placeOrder);
        js.executeScript("arguments[0].click();", placeOrder);

        driver.findElement(By.name("name_on_card")).sendKeys("Test User");
        driver.findElement(By.name("card_number")).sendKeys("4111111111111111");
        driver.findElement(By.name("cvc")).sendKeys("123");
        driver.findElement(By.name("expiry_month")).sendKeys("12");
        driver.findElement(By.name("expiry_year")).sendKeys("2030");

        WebElement submitBtn = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].click();", submitBtn);

        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]")));
        Assert.assertTrue(confirmation.isDisplayed(), "Order confirmation not displayed!");
        System.out.println("✅ Checkout completed successfully");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
