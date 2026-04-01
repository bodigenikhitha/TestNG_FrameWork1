package testCases;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import qedge.march25.AppUtil;

public class FirstTestNG  extends AppUtil{
	@Test
	public void admin()
	{
		driver.findElement(By.xpath("//b[normalize-space()='Admin']")).click();
		Reporter.log("Executing Admin Test",true);
		}
	@Test
	public void pim()
	{
		driver.findElement(By.xpath("//b[normalize-space()='PIM']")).click();
		Reporter.log("Executing Pim Test",true);
		}
	@Test
	public void leave()
	{
		driver.findElement(By.xpath("//b[normalize-space()='Leave']")).click();
		Reporter.log("Executing Leave Test",true);
	}
}
