package qedge.march25;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class AppUtil {
	public static WebDriver driver;
	  @BeforeMethod
	  public static void setUp() {
		  driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.manage().deleteAllCookies();
		  driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		  driver.findElement(By.name("txtUsername")).sendKeys("Admin");
			driver.findElement(By.name("txtPassword")).sendKeys("Qedge123!@#");
			driver.findElement(By.name("Submit")).click();
		  Reporter.log("Running in beforemethod",true);
	  }


	  @AfterMethod
	  public static void tearDown() 
	  {
		driver.quit();
		Reporter.log("Running in AfterMethod",true);
	  }

}
