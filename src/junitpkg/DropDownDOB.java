package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownDOB {


		ChromeDriver driver;
		
		
		@BeforeEach
		public void setup()
		{
			driver = new ChromeDriver();
			driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		}
		
		
		@Test
		public void dateofbirth()
		{
			WebElement dayelmt = driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
			Select day = new Select(dayelmt);
			day.selectByValue("20");
			WebElement mnthelmt = driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
			Select month = new Select(mnthelmt);
			month.selectByVisibleText("APR");
			WebElement yrlmt = driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
			Select year = new Select(yrlmt);
			year.selectByIndex(50);
			
		}
		
		
	
}
