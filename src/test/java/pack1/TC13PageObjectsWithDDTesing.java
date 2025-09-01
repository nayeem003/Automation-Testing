package pack1;

import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class TC13PageObjectsWithDDTesing {
    WebDriver driver;
    String projectpath = System.getProperty("user.dir");
    ExtentReports extent;
    
    @BeforeClass
    public void setupExtent() {
        try {
            // Create Reports folder if not exist
            File reportFolder = new File(projectpath + "\\Reports");
            if (!reportFolder.exists()) reportFolder.mkdir();
            
            extent = new ExtentReports();
            ExtentSparkReporter spark = new ExtentSparkReporter(projectpath + "\\Reports\\TC13_Report.html");
            extent.attachReporter(spark);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test(dataProvider = "logindata")
    public void f(String username, String password, int rowNum) {
        ExtentTest test = extent.createTest("Login Test - Row " + rowNum);
        try {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            Loginpage objlogin = new Loginpage(driver);
            
            boolean loginSuccess = false;
            if (objlogin.usernameisdisplayed()) {
                objlogin.enterusername(username);
                objlogin.enterpassword(password);
                objlogin.clickonbutton();
                
                if (objlogin.dashisdisplayed()) {
                    loginSuccess = true;
                    test.pass("Login successful for " + username);
                } else {
                    test.fail("Login failed for " + username);
                }
            } else {
                test.fail("Username field not displayed");
            }

            // Write result back to Excel
            File file = new File(projectpath + "\\data.xlsx");
            FileInputStream fis = new FileInputStream(file);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(0);
            sheet.getRow(rowNum).createCell(2).setCellValue(loginSuccess ? "PASS" : "FAIL");
            fis.close(); // close before writing
            
            FileOutputStream fos = new FileOutputStream(file);
            workbook.write(fos);
            fos.close();
            workbook.close();
            
            Assert.assertTrue(loginSuccess);

        } catch (Exception e) {
            e.printStackTrace();
            test.fail("Exception: " + e.getMessage());
        } finally {
            if (driver != null) driver.quit();
        }
    }

    @DataProvider
    public Object[][] logindata() throws IOException {
        File file = new File(projectpath + "\\data.xlsx");
        FileInputStream fis = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);
        int rowcount = sheet.getPhysicalNumberOfRows();
        
        Object[][] data = new Object[rowcount][3];
        for (int i = 0; i < rowcount; i++) {
            data[i][0] = sheet.getRow(i).getCell(0).getStringCellValue();
            data[i][1] = sheet.getRow(i).getCell(1).getStringCellValue();
            data[i][2] = i; // pass row number for writing result
        }
        workbook.close();
        fis.close();
        return data;
    }

    @AfterClass
    public void teardown() {
        if (extent != null) extent.flush();
    }
}
