package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocator {

	
	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	@Test
	public void login()
	{
		WebElement username = driver.findElement(By.xpath("//input[@id=\"ulogin\"]"));
		WebElement password = driver.findElement(By.xpath("//input[@id=\"upass\"]"));
		WebElement loginBtn = driver.findElement(By.xpath("//input[@id=\"sub_logbtn\"]"));
		
		username.sendKeys("we@gmail.com");
		password.sendKeys("7890123");
		loginBtn.click();
	}
	
}