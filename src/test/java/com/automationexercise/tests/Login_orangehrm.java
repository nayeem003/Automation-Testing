package com.automationexercise.tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v137.page.model.Screenshot;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.automationexercise.Base.BaseTest;
import com.automationexercise.utility.ExcelUtilities;
import com.automationexercise.utility.screenshotUtilities;

import pack1.Loginpage;


public class Login_orangehrm extends BaseTest{
	WebDriver driver;
	static String projectpath=System.getProperty("user.dir")  ;
  @Test(dataProvider="logindata")
  public void verifylogin(String username, String password) throws IOException {
	  test=extent.createTest("Login with the user:"+username);
	  Loginpage obj=new Loginpage(driver);
	  obj.enterusername(username);
	  obj.enterpassword(password);
	  obj.clickonbutton();
	  
	  String actualtitle=driver.getTitle();
			  if(actualtitle.equalsIgnoreCase("OrangeHR"))
			  {
				  test.pass("Login Successfull and title is matched:"+actualtitle);
			  }
			  else
			  {
				  String screenpath=Screenshot.capture(driver, "Login_Failed:"+username);
				  test.fail("Login unSuccessfull and title is not matched:"+actualtitle)
				  .addScreenCaptureFromPath(screenpath);
				  
			  }
  }
  
  
  @DataProvider
  public Object[][] logindata() throws IOException {
	  
		  String excelpath=projectpath+"\\src\\test\\resources\\Testdata\\data.xlsx";
	 
		return ExcelUtilities.getdata(excelpath,"Sheet1");
	
  
}
}