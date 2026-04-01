package testCases;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Reporter;
import org.testng.annotations.AfterTest;

public class Supply_data{
	WebDriver driver;
	 @BeforeTest
	  public void beforeTest() {
		 driver = new ChromeDriver();
	  }
  @Test(dataProvider = "dp")
  public void AdminLogin(String user, String pass) {
	  driver.manage().window().maximize();
	  driver.manage().deleteAllCookies();
	  driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.name("txtUsername")).sendKeys(user);
	  driver.findElement(By.name("txtPassword")).sendKeys(pass);
	  driver.findElement(By.name("Submit")).click();
	  String Expected = "dashboard";
	  String Actual = driver.getCurrentUrl();
	  if(Actual.contains(Expected))
	  {
		  Reporter.log("Login Success     "+Expected+"           "+Actual,true);
	  }
	  else
	  {
		  String Error_message = driver.findElement(By.id("spanMessage")).getText();
		  Reporter.log(Error_message+"      "+Expected+"      "+Actual,true);
		  }
	  }

  @DataProvider
  public Object[][] dp() {
    Object login[][] = {
      {"Admin" , "Qedge123!@#"},
       { "Admin", "Qedge" },
       {"Test","Qedge123!@#"},
       {"", "Qedge123!2#"},
       {"Admin",""},
       {"Admin","Qedge123!@#"}};
    return login;
  }
  
 

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
