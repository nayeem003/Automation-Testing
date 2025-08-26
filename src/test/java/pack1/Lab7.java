package pack1;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Lab7 {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://letcode.in/alert");

        driver.findElement(By.id("accept")).click();
        Alert simpleAlert = driver.switchTo().alert();
        System.out.println(simpleAlert.getText());
        simpleAlert.accept();

        driver.findElement(By.id("confirm")).click();
        Alert confirmAlert = driver.switchTo().alert();
        System.out.println(confirmAlert.getText());
        confirmAlert.accept();

        driver.findElement(By.id("prompt")).click();
        Alert promptAlert = driver.switchTo().alert();
        System.out.println(promptAlert.getText());
        promptAlert.sendKeys("helloo");
        promptAlert.accept();

        driver.get("https://letcode.in/window");

        System.out.println("Parent window: " + driver.getWindowHandle());

        driver.findElement(By.id("multi")).click();

        Set<String> allWindows = driver.getWindowHandles();
        System.out.println("Total windows: " + allWindows.size());

        for (String window : allWindows) {
            driver.switchTo().window(window);
            System.out.println("Current URL: " + driver.getCurrentUrl());

            if (driver.getCurrentUrl().contains("alert")) {

                driver.findElement(By.id("accept")).click();
                Alert sa = driver.switchTo().alert();
                System.out.println(sa.getText());
                sa.accept();

                driver.findElement(By.id("confirm")).click();
                Alert ca = driver.switchTo().alert();
                System.out.println(ca.getText());
                ca.accept();

                driver.findElement(By.id("prompt")).click();
                Alert pa = driver.switchTo().alert();
                System.out.println(pa.getText());
                pa.sendKeys("hhhhh");
                pa.accept();
            }
        }

        driver.quit();
    }
}
