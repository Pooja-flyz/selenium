package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{ 
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
	}
	
	@Test
	public void Open()
	{
		
//		driver.findElement(By.id("input")).sendKeys("Books");
		WebElement searchfield = driver.findElement(By.name("q"));
		searchfield.sendKeys("Books",Keys.ENTER);

		
	}
	
	
}
