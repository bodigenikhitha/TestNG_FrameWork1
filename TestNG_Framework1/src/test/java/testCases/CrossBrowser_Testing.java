package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowser_Testing {
	WebDriver driver;
	@Parameters({"Browser"})
	@BeforeTest
	  public void beforeTest(String brw) {
		switch (brw) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
			try {
				throw new IllegalArgumentException("Browser Value is not Matching");
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
			break;
		}
		
	}
		
  @Test(dataProvider = "dp")
  public void AdminLogin(String user,String pass) throws Throwable {
	  driver.manage().window().maximize();
	  driver.manage().deleteAllCookies();
	  driver.get("http://orangehrm.qedgetech.com/");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.name("txtUsername")).sendKeys(user);
	  driver.findElement(By.name("txtPassword")).sendKeys(pass);
	  driver.findElement(By.name("Submit")).click();
	  Thread.sleep(2000);
	  String Expected ="dashboard";
	  String Actual = driver.getCurrentUrl();
	  if(Actual.contains(Expected))
	  {
		  Reporter.log("Login Success    "+Expected+"        "+Actual,true);
	  }
	  else
	  {
		  String Error_message = driver.findElement(By.id("spanMessage")).getText();
		  Reporter.log(Error_message+"    "+Expected+"     "+Actual,true);
	  }
	  
  }

  @DataProvider
  public Object[][] dp() {
    Object login[][]= {
    		{"Admin","Qedge123!@#"},
    		{"Admin","Qedge"},
    		{"Test","Qedge123!@#"},
    		{"","Qedge123!@#"},
    		{"Admin",""},
    		{"Admin","Qedge123!@#"}};
	return login;
    
  }
  

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}



