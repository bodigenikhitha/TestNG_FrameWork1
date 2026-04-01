package qedge.march30;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class LoginScript {
	Properties conpro;
	WebDriver driver;
	@Test
	public void adminLogin() throws Throwable
	{
		conpro= new Properties();
		//load property file here
		conpro.load(new FileInputStream("Login.properties"));
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(conpro.getProperty("Url"));
		driver.findElement(By.xpath(conpro.getProperty("Objuser"))).sendKeys(conpro.getProperty("username"));
		driver.findElement(By.xpath(conpro.getProperty("Objpass"))).sendKeys(conpro.getProperty("password"));
		driver.findElement(By.xpath(conpro.getProperty("Objlogin"))).click();
		driver.quit();
		
	}
	}


