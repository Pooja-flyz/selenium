package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaLogin {

	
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
		driver.findElement(By.id("ulogin")).sendKeys("we@gmail.com");
		driver.findElement(By.name("upass")).sendKeys("7890123");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	
}
